package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.Eco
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.DailyEdition
import com.example.data.remote.DefaultSustainabilityData
import com.example.ui.theme.NaturalBorder
import com.example.ui.theme.NaturalEarthBrown
import com.example.ui.theme.NaturalOliveDark
import com.example.ui.theme.NaturalOlivePrimary
import com.example.ui.theme.NaturalSageLight
import com.example.ui.theme.NaturalSageSoft
import com.example.ui.theme.NaturalSurfaceVariant
import com.example.ui.theme.NaturalTextMuted
import com.example.ui.theme.NaturalTextPrimary
import com.example.ui.theme.NaturalTextSecondary

@Composable
fun DailyHeroBanner(
    edition: DailyEdition,
    isScanning: Boolean,
    onScanClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .testTag("daily_hero_banner"),
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = NaturalSurfaceVariant),
        border = BorderStroke(1.dp, NaturalBorder),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            NaturalSurfaceVariant,
                            NaturalSageLight.copy(alpha = 0.9f),
                            NaturalSageSoft.copy(alpha = 0.4f)
                        )
                    )
                )
                .padding(20.dp)
        ) {
            Column {
                // Header meta line: Date & Edition badge
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(20.dp))
                                .background(NaturalOlivePrimary)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        ) {
                            Text(
                                text = "TOP STORY • ISSUE #${edition.issueNumber}",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    letterSpacing = 0.5.sp,
                                    fontWeight = FontWeight.Bold
                                ),
                                color = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = DefaultSustainabilityData.getFormattedDisplayDate(),
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 11.sp),
                            color = NaturalTextSecondary
                        )
                    }

                    // Scanned pulse indicator
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier
                            .clip(CircleShape)
                            .background(NaturalSageLight)
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(6.dp)
                                .clip(CircleShape)
                                .background(NaturalOlivePrimary)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "AI Verified",
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
                            color = NaturalTextPrimary
                        )
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Lead Headline
                Text(
                    text = edition.headline,
                    style = MaterialTheme.typography.displayMedium.copy(
                        fontSize = 21.sp,
                        lineHeight = 27.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    color = NaturalTextPrimary
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Editorial Summary
                Text(
                    text = edition.editorialSummary,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontSize = 13.sp,
                        lineHeight = 19.sp
                    ),
                    color = NaturalTextSecondary
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Climate Metric Pill & Scan Button Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    // Climate Metric Pill
                    Row(
                        modifier = Modifier
                            .weight(1f)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Color.White)
                            .padding(horizontal = 12.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Filled.Bolt,
                            contentDescription = null,
                            tint = NaturalEarthBrown,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = edition.climateMetricLabel,
                                style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp),
                                color = NaturalTextMuted
                            )
                            Text(
                                text = edition.climateMetricValue,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Black
                                ),
                                color = NaturalTextPrimary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    // Scan & Publish Button
                    Button(
                        onClick = onScanClick,
                        enabled = !isScanning,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = NaturalOlivePrimary,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.testTag("hero_scan_publish_button")
                    ) {
                        Icon(
                            imageVector = Icons.Filled.AutoAwesome,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isScanning) "Scanning..." else "Scan & Publish",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold)
                        )
                    }
                }
            }
        }
    }
}

