package com.example.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Newspaper
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Newspaper
import androidx.compose.material.icons.outlined.Radar
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.DailyEdition
import com.example.ui.components.ArticleDetailSheet
import com.example.ui.components.EcoPulseTopBar
import com.example.ui.screens.ArchiveScreen
import com.example.ui.screens.BookmarksScreen
import com.example.ui.screens.ScannerStudioScreen
import com.example.ui.screens.TodayEditionScreen
import com.example.ui.viewmodel.AppTab
import com.example.ui.viewmodel.SustainabilityViewModel

@Composable
fun MainAppScreen(
    viewModel: SustainabilityViewModel = viewModel()
) {
    val selectedTab by viewModel.selectedTab.collectAsStateWithLifecycle()
    val selectedCategory by viewModel.selectedCategory.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val publishingStatus by viewModel.publishingStatus.collectAsStateWithLifecycle()
    val scanTopics by viewModel.scanTopics.collectAsStateWithLifecycle()
    val allEditions by viewModel.allEditions.collectAsStateWithLifecycle()
    val todayArticles by viewModel.todayArticles.collectAsStateWithLifecycle()
    val bookmarkedArticles by viewModel.bookmarkedArticles.collectAsStateWithLifecycle()
    val selectedEditionDate by viewModel.selectedEditionDate.collectAsStateWithLifecycle()
    val selectedArticle by viewModel.selectedArticle.collectAsStateWithLifecycle()
    val completedActions by viewModel.completedActions.collectAsStateWithLifecycle()

    val isPlayingAudio by viewModel.audioReader.isPlaying.collectAsStateWithLifecycle()
    val playingAudioTitle by viewModel.audioReader.currentlyPlayingTitle.collectAsStateWithLifecycle()
    val speechRate by viewModel.audioReader.speechRate.collectAsStateWithLifecycle()

    val latestEdition: DailyEdition? = allEditions.firstOrNull()

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                EcoPulseTopBar(
                    issueNumber = latestEdition?.issueNumber ?: 184,
                    isScanning = publishingStatus.isScanning,
                    searchQuery = searchQuery,
                    onSearchQueryChange = { viewModel.updateSearchQuery(it) },
                    onScanClick = { viewModel.triggerScanAndPublish() }
                )
            },
            bottomBar = {
                NavigationBar(
                    modifier = Modifier
                        .windowInsetsPadding(WindowInsets.navigationBars)
                        .testTag("ecopulse_bottom_nav"),
                    containerColor = MaterialTheme.colorScheme.surface,
                    tonalElevation = 0.dp
                ) {
                    NavigationBarItem(
                        selected = selectedTab == AppTab.TODAY_EDITION,
                        onClick = { viewModel.selectTab(AppTab.TODAY_EDITION) },
                        icon = {
                            Icon(
                                imageVector = if (selectedTab == AppTab.TODAY_EDITION) Icons.Filled.Newspaper else Icons.Outlined.Newspaper,
                                contentDescription = "Today's Edition"
                            )
                        },
                        label = { Text("Today", fontWeight = if (selectedTab == AppTab.TODAY_EDITION) FontWeight.Bold else FontWeight.Normal) },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("nav_tab_today")
                    )

                    NavigationBarItem(
                        selected = selectedTab == AppTab.SCANNER_STUDIO,
                        onClick = { viewModel.selectTab(AppTab.SCANNER_STUDIO) },
                        icon = {
                            Icon(
                                imageVector = if (selectedTab == AppTab.SCANNER_STUDIO) Icons.Filled.Radar else Icons.Outlined.Radar,
                                contentDescription = "Scanner Studio"
                            )
                        },
                        label = { Text("Scanner", fontWeight = if (selectedTab == AppTab.SCANNER_STUDIO) FontWeight.Bold else FontWeight.Normal) },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("nav_tab_scanner")
                    )

                    NavigationBarItem(
                        selected = selectedTab == AppTab.ARCHIVE,
                        onClick = { viewModel.selectTab(AppTab.ARCHIVE) },
                        icon = {
                            Icon(
                                imageVector = if (selectedTab == AppTab.ARCHIVE) Icons.Filled.History else Icons.Outlined.History,
                                contentDescription = "Archives"
                            )
                        },
                        label = { Text("Archives", fontWeight = if (selectedTab == AppTab.ARCHIVE) FontWeight.Bold else FontWeight.Normal) },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("nav_tab_archives")
                    )

                    NavigationBarItem(
                        selected = selectedTab == AppTab.BOOKMARKS,
                        onClick = { viewModel.selectTab(AppTab.BOOKMARKS) },
                        icon = {
                            Icon(
                                imageVector = if (selectedTab == AppTab.BOOKMARKS) Icons.Filled.Bookmark else Icons.Filled.BookmarkBorder,
                                contentDescription = "Saved"
                            )
                        },
                        label = { Text("Saved", fontWeight = if (selectedTab == AppTab.BOOKMARKS) FontWeight.Bold else FontWeight.Normal) },
                        colors = NavigationBarItemDefaults.colors(
                            indicatorColor = MaterialTheme.colorScheme.secondaryContainer,
                            selectedIconColor = MaterialTheme.colorScheme.primary,
                            selectedTextColor = MaterialTheme.colorScheme.primary,
                            unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.testTag("nav_tab_saved")
                    )
                }
            }
        ) { innerPadding ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                AnimatedContent(
                    targetState = selectedTab,
                    transitionSpec = { fadeIn() togetherWith fadeOut() },
                    label = "tab_content"
                ) { tab ->
                    when (tab) {
                        AppTab.TODAY_EDITION -> {
                            TodayEditionScreen(
                                currentEdition = latestEdition,
                                articles = todayArticles,
                                publishingStatus = publishingStatus,
                                selectedCategory = selectedCategory,
                                isPlayingAudio = isPlayingAudio,
                                playingAudioTitle = playingAudioTitle,
                                speechRate = speechRate,
                                completedActions = completedActions,
                                onSelectCategory = { viewModel.selectCategory(it) },
                                onArticleClick = { viewModel.openArticle(it) },
                                onToggleBookmark = { viewModel.toggleBookmark(it) },
                                onPlayArticleAudio = { viewModel.playArticleAudio(it) },
                                onPlayBriefingAudio = {
                                    if (latestEdition != null) {
                                        viewModel.playDailyBriefingAudio(latestEdition, todayArticles)
                                    }
                                },
                                onStopAudio = { viewModel.audioReader.stop() },
                                onToggleSpeechRate = { viewModel.audioReader.toggleSpeechRate() },
                                onScanAndPublish = { viewModel.triggerScanAndPublish() },
                                onToggleActionPledge = { viewModel.toggleDailyActionPledge(it) }
                            )
                        }

                        AppTab.SCANNER_STUDIO -> {
                            ScannerStudioScreen(
                                publishingStatus = publishingStatus,
                                scanTopics = scanTopics,
                                onToggleTopic = { viewModel.toggleScanTopic(it) },
                                onAddTopic = { viewModel.addCustomFocusTopic(it) },
                                onScanAndPublishFullEdition = { viewModel.triggerScanAndPublish() },
                                onScanSpecificTopic = { viewModel.scanCustomTopic(it) }
                            )
                        }

                        AppTab.ARCHIVE -> {
                            ArchiveScreen(
                                editions = allEditions,
                                selectedEditionDate = selectedEditionDate,
                                articlesForSelectedEdition = todayArticles,
                                onSelectEdition = { viewModel.selectEditionDate(it) },
                                onArticleClick = { viewModel.openArticle(it) },
                                onToggleBookmark = { viewModel.toggleBookmark(it) },
                                onPlayAudio = { viewModel.playArticleAudio(it) }
                            )
                        }

                        AppTab.BOOKMARKS -> {
                            BookmarksScreen(
                                bookmarkedArticles = bookmarkedArticles,
                                onArticleClick = { viewModel.openArticle(it) },
                                onToggleBookmark = { viewModel.toggleBookmark(it) },
                                onPlayAudio = { viewModel.playArticleAudio(it) }
                            )
                        }
                    }
                }
            }
        }

        // Full Reader Sheet if an article is selected
        selectedArticle?.let { article ->
            ArticleDetailSheet(
                article = article,
                onClose = { viewModel.closeArticle() },
                onToggleBookmark = { viewModel.toggleBookmark(article) },
                onPlayAudio = { viewModel.playArticleAudio(article) }
            )
        }
    }
}
