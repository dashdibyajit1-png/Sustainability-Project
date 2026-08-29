package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Eco
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DailyEdition
import com.example.data.model.PublishingStatus
import com.example.data.model.SustainabilityArticle
import com.example.data.model.SustainabilityCategory
import com.example.ui.components.AudioBriefingBar
import com.example.ui.components.CategoryIcon
import com.example.ui.components.DailyHeroBanner
import com.example.ui.components.EcoActionPledgeCard
import com.example.ui.components.ScanningRadarOverlay
import com.example.ui.components.SustainabilityArticleCard
import com.example.ui.theme.NaturalBorder
import com.example.ui.theme.NaturalOlivePrimary
import com.example.ui.theme.NaturalSageLight
import com.example.ui.theme.NaturalSurface
import com.example.ui.theme.NaturalTextMuted
import com.example.ui.theme.NaturalTextPrimary
import com.example.ui.theme.NaturalTextSecondary

@Composable
fun TodayEditionScreen(
    currentEdition: DailyEdition?,
    articles: List<SustainabilityArticle>,
    publishingStatus: PublishingStatus,
    selectedCategory: SustainabilityCategory,
    isPlayingAudio: Boolean,
    playingAudioTitle: String,
    speechRate: Float,
    completedActions: Set<String>,
    onSelectCategory: (SustainabilityCategory) -> Unit,
    onArticleClick: (SustainabilityArticle) -> Unit,
    onToggleBookmark: (SustainabilityArticle) -> Unit,
    onPlayArticleAudio: (SustainabilityArticle) -> Unit,
    onPlayBriefingAudio: () -> Unit,
    onStopAudio: () -> Unit,
    onToggleSpeechRate: () -> Unit,
    onScanAndPublish: () -> Unit,
    onToggleActionPledge: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("today_edition_list"),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Scanning overlay
        item {
            AnimatedVisibility(visible = publishingStatus.isScanning) {
                ScanningRadarOverlay(
                    currentPhase = publishingStatus.currentScanPhase,
                    progress = publishingStatus.scanProgress
                )
            }
        }

        // Daily Hero Editorial Banner
        if (currentEdition != null) {
            item {
                DailyHeroBanner(
                    edition = currentEdition,
                    isScanning = publishingStatus.isScanning,
                    onScanClick = onScanAndPublish
                )
            }
        }

        // Audio Briefing Player
        item {
            AudioBriefingBar(
                isPlaying = isPlayingAudio,
                playingTitle = playingAudioTitle,
                speechRate = speechRate,
                onPlayBriefing = {
                    if (currentEdition != null) onPlayBriefingAudio()
                },
                onStop = onStopAudio,
                onToggleSpeed = onToggleSpeechRate
            )
        }

        // Daily Eco Action Pledge
        if (currentEdition != null && currentEdition.ecoActionOfTheDay.isNotBlank()) {
            item {
                val actionKey = "action_${currentEdition.editionDate}"
                EcoActionPledgeCard(
                    actionText = currentEdition.ecoActionOfTheDay,
                    isCompleted = completedActions.contains(actionKey),
                    onToggle = { onToggleActionPledge(actionKey) }
                )
            }
        }

        // Category Filter Horizontal Row
        item {
            Column {
                Text(
                    text = "Sustainability Domains",
                    style = MaterialTheme.typography.titleMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    ),
                    color = NaturalTextPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    SustainabilityCategory.entries.forEach { category ->
                        val isSelected = selectedCategory == category
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(
                                    if (isSelected) NaturalOlivePrimary
                                    else NaturalSurface
                                )
                                .border(
                                    1.dp,
                                    if (isSelected) NaturalOlivePrimary else NaturalBorder,
                                    RoundedCornerShape(20.dp)
                                )
                                .clickable { onSelectCategory(category) }
                                .padding(horizontal = 14.dp, vertical = 8.dp)
                                .testTag("category_filter_${category.name}"),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            CategoryIcon(
                                category = category,
                                tint = if (isSelected) Color.White else NaturalOlivePrimary
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = category.displayName,
                                style = MaterialTheme.typography.labelSmall.copy(
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                    fontSize = 12.sp
                                ),
                                color = if (isSelected) Color.White else NaturalTextPrimary
                            )
                        }
                    }
                }
            }
        }

        // Articles Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Scanned Stories (${articles.size})",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = NaturalTextPrimary
                )
                Text(
                    text = "Ranked by Eco Impact",
                    style = MaterialTheme.typography.bodySmall,
                    color = NaturalTextMuted
                )
            }
        }

        // Scanned Articles
        if (articles.isEmpty()) {
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = Icons.Filled.SearchOff,
                        contentDescription = null,
                        tint = NaturalTextMuted,
                        modifier = Modifier.size(48.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "No articles matching selected filter",
                        style = MaterialTheme.typography.titleMedium,
                        color = NaturalTextPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Try clearing filters or triggering an AI scan.",
                        style = MaterialTheme.typography.bodySmall,
                        color = NaturalTextMuted
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Button(
                        onClick = onScanAndPublish,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = NaturalOlivePrimary,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Text("Scan New Signals")
                    }
                }
            }
        } else {
            items(articles, key = { it.id }) { article ->
                SustainabilityArticleCard(
                    article = article,
                    onClick = { onArticleClick(article) },
                    onToggleBookmark = { onToggleBookmark(article) },
                    onPlayAudio = { onPlayArticleAudio(article) }
                )
            }
        }
    }
}

