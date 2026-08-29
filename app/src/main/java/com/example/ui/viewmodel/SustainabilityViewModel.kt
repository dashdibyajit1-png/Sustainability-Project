package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.model.DailyEdition
import com.example.data.model.PublishingStatus
import com.example.data.model.ScanTopic
import com.example.data.model.SustainabilityArticle
import com.example.data.model.SustainabilityCategory
import com.example.data.remote.DefaultSustainabilityData
import com.example.data.repository.SustainabilityRepository
import com.example.util.AudioReader
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class AppTab(val title: String) {
    TODAY_EDITION("Today's Edition"),
    SCANNER_STUDIO("Scanner Studio"),
    ARCHIVE("Archives"),
    BOOKMARKS("Saved")
}

class SustainabilityViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: SustainabilityRepository
    val audioReader = AudioReader(application)

    init {
        val database = AppDatabase.getDatabase(application)
        repository = SustainabilityRepository(database.newsDao())
        viewModelScope.launch {
            repository.ensureInitialDataLoaded()
        }
    }

    private val _selectedTab = MutableStateFlow(AppTab.TODAY_EDITION)
    val selectedTab: StateFlow<AppTab> = _selectedTab.asStateFlow()

    private val _selectedCategory = MutableStateFlow(SustainabilityCategory.ALL)
    val selectedCategory: StateFlow<SustainabilityCategory> = _selectedCategory.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _selectedEditionDate = MutableStateFlow(DefaultSustainabilityData.getTodayDateString())
    val selectedEditionDate: StateFlow<String> = _selectedEditionDate.asStateFlow()

    private val _selectedArticle = MutableStateFlow<SustainabilityArticle?>(null)
    val selectedArticle: StateFlow<SustainabilityArticle?> = _selectedArticle.asStateFlow()

    private val _completedActions = MutableStateFlow<Set<String>>(emptySet())
    val completedActions: StateFlow<Set<String>> = _completedActions.asStateFlow()

    val publishingStatus: StateFlow<PublishingStatus> = repository.publishingStatus

    val scanTopics: StateFlow<List<ScanTopic>> = repository.scanTopics

    val allEditions: StateFlow<List<DailyEdition>> = repository.getAllEditions()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val todayArticles: StateFlow<List<SustainabilityArticle>> = combine(
        repository.getAllArticles(),
        _selectedCategory,
        _searchQuery,
        _selectedEditionDate,
        _selectedTab
    ) { articles, category, query, editionDate, tab ->
        articles.filter { article ->
            val matchesCategory = if (category == SustainabilityCategory.ALL) true else article.category == category
            val matchesQuery = if (query.isBlank()) true else {
                article.title.contains(query, ignoreCase = true) ||
                        article.summary.contains(query, ignoreCase = true) ||
                        article.tags.any { it.contains(query, ignoreCase = true) }
            }
            val matchesDate = if (tab == AppTab.ARCHIVE) {
                article.editionDate == editionDate
            } else true

            matchesCategory && matchesQuery && matchesDate
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bookmarkedArticles: StateFlow<List<SustainabilityArticle>> = repository.getBookmarkedArticles()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun selectTab(tab: AppTab) {
        _selectedTab.value = tab
    }

    fun selectCategory(category: SustainabilityCategory) {
        _selectedCategory.value = category
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun selectEditionDate(dateString: String) {
        _selectedEditionDate.value = dateString
    }

    fun openArticle(article: SustainabilityArticle) {
        _selectedArticle.value = article
    }

    fun closeArticle() {
        _selectedArticle.value = null
    }

    fun toggleBookmark(article: SustainabilityArticle) {
        viewModelScope.launch {
            repository.toggleBookmark(article.id, article.isBookmarked)
            if (_selectedArticle.value?.id == article.id) {
                _selectedArticle.value = _selectedArticle.value?.copy(isBookmarked = !article.isBookmarked)
            }
        }
    }

    fun triggerScanAndPublish(customTopic: String? = null) {
        viewModelScope.launch {
            repository.scanAndPublishToday(customTopic)
        }
    }

    fun scanCustomTopic(topic: String) {
        viewModelScope.launch {
            repository.scanCustomTopicAndAdd(topic)
        }
    }

    fun toggleScanTopic(topicId: String) {
        repository.toggleTopic(topicId)
    }

    fun addCustomFocusTopic(name: String) {
        repository.addCustomTopic(name)
    }

    fun toggleDailyActionPledge(actionKey: String) {
        val current = _completedActions.value
        _completedActions.value = if (current.contains(actionKey)) current - actionKey else current + actionKey
    }

    fun playDailyBriefingAudio(edition: DailyEdition, articles: List<SustainabilityArticle>) {
        val briefingText = buildString {
            append("This is your EcoPulse Daily Sustainability Briefing for issue number ${edition.issueNumber}. ")
            append("Today's lead headline: ${edition.headline}. ")
            append("${edition.editorialSummary} ")
            append("Today's climate milestone index: ${edition.climateMetricLabel}, measuring ${edition.climateMetricValue}. ")
            append("Top scanned stories today: ")
            articles.take(3).forEachIndexed { index, art ->
                append("Story ${index + 1}: ${art.title}. In ${art.category.displayName}. ${art.summary} ")
            }
            append("Today's recommended eco action: ${edition.ecoActionOfTheDay}. Thank you for tracking our planet's sustainability.")
        }
        audioReader.speak("Daily Edition #${edition.issueNumber}", briefingText)
    }

    fun playArticleAudio(article: SustainabilityArticle) {
        val speechText = "${article.title}. Published by ${article.source}. Impact score: ${article.impactScore} out of 100. ${article.summary}. Full story: ${article.fullContent}. Action tip: ${article.actionableTip}"
        audioReader.speak(article.title, speechText)
    }

    override fun onCleared() {
        super.onCleared()
        audioReader.shutdown()
    }
}
