package com.example.data.repository

import com.example.data.local.DailyEditionEntity
import com.example.data.local.NewsDao
import com.example.data.local.NewsEntity
import com.example.data.model.DailyEdition
import com.example.data.model.PublishingStatus
import com.example.data.model.ScanTopic
import com.example.data.model.SustainabilityArticle
import com.example.data.remote.DefaultSustainabilityData
import com.example.data.remote.GeminiScannerEngine
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class SustainabilityRepository(
    private val newsDao: NewsDao,
    private val scannerEngine: GeminiScannerEngine = GeminiScannerEngine()
) {
    private val _publishingStatus = MutableStateFlow(
        PublishingStatus(
            isScanning = false,
            currentScanPhase = "Ready",
            scanProgress = 0f,
            autoPublishDaily = true,
            streakDays = 14
        )
    )
    val publishingStatus: StateFlow<PublishingStatus> = _publishingStatus.asStateFlow()

    private val _scanTopics = MutableStateFlow(
        listOf(
            ScanTopic("t1", "Clean Energy & Storage", true, "renewable solar wind sodium battery grid"),
            ScanTopic("t2", "Climate Tech & DAC", true, "carbon capture geothermal fusion green hydrogen"),
            ScanTopic("t3", "Circular Economy & Bio-Recycling", true, "plastic recycling zero waste circular materials"),
            ScanTopic("t4", "Ocean Health & Marine Treaties", true, "ocean conservation blue carbon coral reefs"),
            ScanTopic("t5", "Forests & Regenerative Agriculture", true, "reforestation agroforestry biodiversity soil health"),
            ScanTopic("t6", "Urban Decarbonization", true, "electric transit EV micro-mobility smart green cities")
        )
    )
    val scanTopics: StateFlow<List<ScanTopic>> = _scanTopics.asStateFlow()

    fun getArticlesForEdition(date: String): Flow<List<SustainabilityArticle>> {
        return newsDao.getArticlesForEdition(date).map { list ->
            list.map { it.toDomain() }
        }
    }

    fun getAllArticles(): Flow<List<SustainabilityArticle>> {
        return newsDao.getAllArticles().map { list ->
            list.map { it.toDomain() }
        }
    }

    fun getBookmarkedArticles(): Flow<List<SustainabilityArticle>> {
        return newsDao.getBookmarkedArticles().map { list ->
            list.map { it.toDomain() }
        }
    }

    fun getArticlesByCategory(categoryName: String): Flow<List<SustainabilityArticle>> {
        return if (categoryName == "ALL") {
            getAllArticles()
        } else {
            newsDao.getArticlesByCategory(categoryName).map { list ->
                list.map { it.toDomain() }
            }
        }
    }

    fun searchArticles(query: String): Flow<List<SustainabilityArticle>> {
        return newsDao.searchArticles(query).map { list ->
            list.map { it.toDomain() }
        }
    }

    fun getAllEditions(): Flow<List<DailyEdition>> {
        return newsDao.getAllEditions().map { list ->
            list.map { it.toDomain() }
        }
    }

    suspend fun getEditionByDate(date: String): DailyEdition? = withContext(Dispatchers.IO) {
        newsDao.getEditionByDate(date)?.toDomain()
    }

    suspend fun toggleBookmark(articleId: String, isCurrentlyBookmarked: Boolean) = withContext(Dispatchers.IO) {
        newsDao.setBookmark(articleId, !isCurrentlyBookmarked)
    }

    fun toggleTopic(topicId: String) {
        _scanTopics.value = _scanTopics.value.map {
            if (it.id == topicId) it.copy(isEnabled = !it.isEnabled) else it
        }
    }

    fun addCustomTopic(name: String) {
        if (name.isBlank()) return
        val newTopic = ScanTopic(
            id = "custom_${System.currentTimeMillis()}",
            name = name.trim(),
            isEnabled = true,
            queryKeyword = name.trim().lowercase()
        )
        _scanTopics.value = _scanTopics.value + newTopic
    }

    suspend fun ensureInitialDataLoaded() = withContext(Dispatchers.IO) {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        val existingEdition = newsDao.getEditionByDate(today)

        if (existingEdition == null) {
            // Load initial daily edition
            val defaultEdition = DefaultSustainabilityData.getDefaultTodayEdition(today)
            val defaultArticles = DefaultSustainabilityData.getDefaultTodayArticles(today)

            newsDao.insertEdition(DailyEditionEntity.fromDomain(defaultEdition))
            newsDao.insertArticles(defaultArticles.map { NewsEntity.fromDomain(it) })

            // Insert 2 past editions for rich archive browsing
            insertPastArchiveEditions()
        }

        val totalCount = newsDao.getTotalArticleCount()
        _publishingStatus.value = _publishingStatus.value.copy(
            totalArticlesScanned = totalCount,
            lastPublishTime = System.currentTimeMillis()
        )
    }

    private suspend fun insertPastArchiveEditions() {
        val yDate = "2026-08-28"
        val yEdition = DailyEdition(
            editionDate = yDate,
            issueNumber = 183,
            headline = "Global Solar Investment Overtakes Total Fossil Oil Capital Spending",
            editorialSummary = "Investments in solar photovoltaics and battery storage reached parity with oil and gas extraction, signaling a major financial shift toward renewables.",
            climateMetricLabel = "Annual Clean Capex",
            climateMetricValue = "$1.8 Trillion",
            ecoActionOfTheDay = "Choose sustainable banking providers that exclude fossil fuel exploration financing.",
            publishedTimestamp = System.currentTimeMillis() - 86400000L,
            articleCount = 3,
            isPublished = true
        )
        val yArticles = listOf(
            SustainabilityArticle(
                id = "art_y_1",
                title = "Clean Energy Capital Reaches Global Milestone",
                summary = "Renewable infrastructure capital allocation sets all-time record worldwide.",
                fullContent = "Financial disclosures reveal clean energy transition funds exceeded traditional energy expenditures for the fourth consecutive quarter.",
                category = com.example.data.model.SustainabilityCategory.CLEAN_ENERGY,
                source = "Clean Money Journal",
                publishedDate = "Aug 28, 2026",
                editionDate = yDate,
                impactScore = 93,
                impactType = "Financial Pivot",
                keyTakeaways = listOf("Solar and wind capture 68% of new energy investments", "Institutional capital accelerating divestment"),
                actionableTip = "Review personal retirement and investment funds for ESG and clean energy allocations.",
                readTimeMinutes = 3,
                timestamp = System.currentTimeMillis() - 86400000L
            )
        )

        val d2Date = "2026-08-27"
        val d2Edition = DailyEdition(
            editionDate = d2Date,
            issueNumber = 182,
            headline = "Breakthrough in Geothermal Closed-Loop Power for Urban Centers",
            editorialSummary = "Superdeep drilling innovations allow zero-emission baseload geothermal power anywhere on Earth regardless of volcanic geography.",
            climateMetricLabel = "24/7 Clean Baseload Potential",
            climateMetricValue = "3,500 GW Global",
            ecoActionOfTheDay = "Support municipal district heating and heat-pump conversion incentives.",
            publishedTimestamp = System.currentTimeMillis() - 172800000L,
            articleCount = 2,
            isPublished = true
        )

        newsDao.insertEdition(DailyEditionEntity.fromDomain(yEdition))
        newsDao.insertArticles(yArticles.map { NewsEntity.fromDomain(it) })
        newsDao.insertEdition(DailyEditionEntity.fromDomain(d2Edition))
    }

    suspend fun scanAndPublishToday(customTopicQuery: String? = null) = withContext(Dispatchers.IO) {
        _publishingStatus.value = _publishingStatus.value.copy(
            isScanning = true,
            currentScanPhase = "Initializing radar scanner...",
            scanProgress = 0.1f
        )

        val enabledTopicNames = _scanTopics.value.filter { it.isEnabled }.map { it.name }

        try {
            val (edition, articles) = scannerEngine.scanAndPublishDailyEdition(
                topics = enabledTopicNames,
                customFocusQuery = customTopicQuery,
                onProgressUpdate = { phase, progress ->
                    _publishingStatus.value = _publishingStatus.value.copy(
                        currentScanPhase = phase,
                        scanProgress = progress
                    )
                }
            )

            // Save to Room database
            newsDao.insertEdition(DailyEditionEntity.fromDomain(edition))
            newsDao.insertArticles(articles.map { NewsEntity.fromDomain(it) })

            val totalCount = newsDao.getTotalArticleCount()
            _publishingStatus.value = _publishingStatus.value.copy(
                isScanning = false,
                currentScanPhase = "Published Edition #${edition.issueNumber}",
                scanProgress = 1.0f,
                lastPublishTime = System.currentTimeMillis(),
                totalArticlesScanned = totalCount
            )
        } catch (e: Exception) {
            _publishingStatus.value = _publishingStatus.value.copy(
                isScanning = false,
                currentScanPhase = "Scan failed: ${e.localizedMessage ?: "Unknown"}",
                scanProgress = 0f
            )
        }
    }

    suspend fun scanCustomTopicAndAdd(topicName: String) = withContext(Dispatchers.IO) {
        _publishingStatus.value = _publishingStatus.value.copy(
            isScanning = true,
            currentScanPhase = "Scanning spotlight: $topicName",
            scanProgress = 0.4f
        )

        try {
            val article = scannerEngine.scanSpecificTopic(topicName)
            newsDao.insertArticle(NewsEntity.fromDomain(article))

            val totalCount = newsDao.getTotalArticleCount()
            _publishingStatus.value = _publishingStatus.value.copy(
                isScanning = false,
                currentScanPhase = "Added custom story to edition",
                scanProgress = 1.0f,
                totalArticlesScanned = totalCount
            )
        } catch (e: Exception) {
            _publishingStatus.value = _publishingStatus.value.copy(
                isScanning = false,
                currentScanPhase = "Failed to scan topic",
                scanProgress = 0f
            )
        }
    }
}
