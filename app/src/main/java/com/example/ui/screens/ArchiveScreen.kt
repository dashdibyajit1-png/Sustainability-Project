package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.History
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DailyEdition
import com.example.data.model.SustainabilityArticle
import com.example.ui.components.SustainabilityArticleCard
import com.example.ui.theme.NaturalBorder
import com.example.ui.theme.NaturalOlivePrimary
import com.example.ui.theme.NaturalSageLight
import com.example.ui.theme.NaturalSurface
import com.example.ui.theme.NaturalTextMuted
import com.example.ui.theme.NaturalTextPrimary
import com.example.ui.theme.NaturalTextSecondary

@Composable
fun ArchiveScreen(
    editions: List<DailyEdition>,
    selectedEditionDate: String,
    articlesForSelectedEdition: List<SustainabilityArticle>,
    onSelectEdition: (String) -> Unit,
    onArticleClick: (SustainabilityArticle) -> Unit,
    onToggleBookmark: (SustainabilityArticle) -> Unit,
    onPlayAudio: (SustainabilityArticle) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("archive_screen_list"),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Filled.History,
                    contentDescription = null,
                    tint = NaturalOlivePrimary,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = "Daily Edition Archives",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                        color = NaturalTextPrimary
                    )
                    Text(
                        text = "Browse historical sustainability briefings published on previous days",
                        style = MaterialTheme.typography.bodySmall,
                        color = NaturalTextMuted
                    )
                }
            }
        }

        // Editions List / Timeline
        item {
            Text(
                text = "Select Published Edition",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = NaturalTextPrimary
            )
        }

        items(editions, key = { it.editionDate }) { edition ->
            val isSelected = edition.editionDate == selectedEditionDate
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onSelectEdition(edition.editionDate) }
                    .testTag("edition_item_${edition.editionDate}"),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (isSelected) NaturalSageLight else NaturalSurface
                ),
                border = BorderStroke(1.dp, if (isSelected) NaturalOlivePrimary else NaturalBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(if (isSelected) NaturalOlivePrimary else NaturalSageLight),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "#${edition.issueNumber}",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = if (isSelected) Color.White else NaturalOlivePrimary
                            )
                        )
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = edition.editionDate,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = NaturalOlivePrimary
                            )
                            Text(
                                text = " • ${edition.articleCount} stories",
                                style = MaterialTheme.typography.labelSmall,
                                color = NaturalTextMuted
                            )
                        }
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = edition.headline,
                            style = MaterialTheme.typography.titleSmall.copy(
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp
                            ),
                            color = NaturalTextPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                        contentDescription = null,
                        tint = if (isSelected) NaturalOlivePrimary else NaturalTextMuted,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        // Stories in Selected Edition
        item {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Stories for Edition ($selectedEditionDate)",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = NaturalTextPrimary
            )
        }

        items(articlesForSelectedEdition, key = { it.id }) { article ->
            SustainabilityArticleCard(
                article = article,
                onClick = { onArticleClick(article) },
                onToggleBookmark = { onToggleBookmark(article) },
                onPlayAudio = { onPlayAudio(article) }
            )
        }
    }
}

