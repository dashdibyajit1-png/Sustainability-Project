package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Radar
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.PublishingStatus
import com.example.data.model.ScanTopic
import com.example.ui.components.ScanningRadarOverlay
import com.example.ui.theme.NaturalBorder
import com.example.ui.theme.NaturalEarthBrown
import com.example.ui.theme.NaturalOliveDark
import com.example.ui.theme.NaturalOlivePrimary
import com.example.ui.theme.NaturalSageLight
import com.example.ui.theme.NaturalSurface
import com.example.ui.theme.NaturalSurfaceVariant
import com.example.ui.theme.NaturalSurfaceWarm
import com.example.ui.theme.NaturalTextMuted
import com.example.ui.theme.NaturalTextPrimary
import com.example.ui.theme.NaturalTextSecondary

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ScannerStudioScreen(
    publishingStatus: PublishingStatus,
    scanTopics: List<ScanTopic>,
    onToggleTopic: (String) -> Unit,
    onAddTopic: (String) -> Unit,
    onScanAndPublishFullEdition: () -> Unit,
    onScanSpecificTopic: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var customQueryText by remember { mutableStateOf("") }
    var showAddTopicDialog by remember { mutableStateOf(false) }
    var newTopicName by remember { mutableStateOf("") }
    var autoPublishEnabled by remember { mutableStateOf(true) }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("scanner_studio_screen"),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Scanning overlay
        if (publishingStatus.isScanning) {
            item {
                ScanningRadarOverlay(
                    currentPhase = publishingStatus.currentScanPhase,
                    progress = publishingStatus.scanProgress
                )
            }
        }

        // Daily Publisher Status Banner
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = NaturalOliveDark),
                border = BorderStroke(1.dp, NaturalBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Schedule,
                                contentDescription = null,
                                tint = NaturalSageLight,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "DAILY PUBLISHER ENGINE",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = NaturalSageLight
                            )
                        }

                        Switch(
                            checked = autoPublishEnabled,
                            onCheckedChange = { autoPublishEnabled = it },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = NaturalOlivePrimary,
                                checkedTrackColor = NaturalSageLight,
                                uncheckedThumbColor = NaturalTextMuted,
                                uncheckedTrackColor = NaturalBorder
                            ),
                            modifier = Modifier.testTag("auto_publish_switch")
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = "Automated Morning Eco Dispatch",
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Text(
                        text = "Scans global environmental registries, grid data & climate tech breakthroughs every 24h to curate today's published edition.",
                        style = MaterialTheme.typography.bodyMedium.copy(color = Color.White.copy(alpha = 0.85f))
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Stats row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        StatItem(
                            label = "Articles Scanned",
                            value = "${publishingStatus.totalArticlesScanned}",
                            icon = Icons.Filled.Radar
                        )
                        StatItem(
                            label = "Active Streak",
                            value = "${publishingStatus.streakDays} Days",
                            icon = Icons.Filled.LocalFireDepartment
                        )
                        StatItem(
                            label = "Cadence",
                            value = "Every 24h",
                            icon = Icons.Filled.CalendarMonth
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = onScanAndPublishFullEdition,
                        enabled = !publishingStatus.isScanning,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = NaturalSageLight,
                            contentColor = NaturalOliveDark
                        ),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("studio_full_scan_button")
                    ) {
                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = NaturalOliveDark)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (publishingStatus.isScanning) "AI Scanning in Progress..." else "Trigger Live AI Scan & Publish",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = NaturalOliveDark
                        )
                    }
                }
            }
        }

        // Targeted Spotlight Scanner Card
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = NaturalSurface),
                border = BorderStroke(1.dp, NaturalBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Psychology,
                            contentDescription = null,
                            tint = NaturalOlivePrimary,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "Targeted Sustainability Spotlight",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = NaturalTextPrimary
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = "Enter any specific climate topic, technology, or regional policy to scan & synthesize an in-depth story into today's edition.",
                        style = MaterialTheme.typography.bodySmall,
                        color = NaturalTextSecondary
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = customQueryText,
                        onValueChange = { customQueryText = it },
                        placeholder = { Text("E.g. Perovskite solar cells, Mangrove restoration...", color = NaturalTextMuted) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("custom_topic_scan_input"),
                        shape = RoundedCornerShape(16.dp),
                        singleLine = true,
                        leadingIcon = {
                            Icon(Icons.Filled.Search, contentDescription = null, tint = NaturalOlivePrimary)
                        },
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = NaturalOlivePrimary,
                            unfocusedBorderColor = NaturalBorder,
                            focusedContainerColor = NaturalSurfaceWarm,
                            unfocusedContainerColor = NaturalSurfaceWarm
                        )
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Button(
                        onClick = {
                            if (customQueryText.isNotBlank()) {
                                onScanSpecificTopic(customQueryText)
                                customQueryText = ""
                            }
                        },
                        enabled = customQueryText.isNotBlank() && !publishingStatus.isScanning,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = NaturalOlivePrimary,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("custom_topic_scan_btn")
                    ) {
                        Icon(Icons.Filled.Radar, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Scan & Publish Spotlight Story")
                    }
                }
            }
        }

        // Active Scanner Focus Channels
        item {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = NaturalSurface),
                border = BorderStroke(1.dp, NaturalBorder),
                elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Tune,
                                contentDescription = null,
                                tint = NaturalOlivePrimary,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Active Scanner Channels",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = NaturalTextPrimary
                            )
                        }

                        TextButton(
                            onClick = { showAddTopicDialog = true },
                            modifier = Modifier.testTag("add_topic_button")
                        ) {
                            Icon(Icons.Filled.Add, contentDescription = null, modifier = Modifier.size(16.dp), tint = NaturalOlivePrimary)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Add Focus", color = NaturalOlivePrimary, fontWeight = FontWeight.Bold)
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Toggle domains included in automated daily sustainability briefings:",
                        style = MaterialTheme.typography.bodySmall,
                        color = NaturalTextSecondary
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        scanTopics.forEach { topic ->
                            Row(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(16.dp))
                                    .background(
                                        if (topic.isEnabled) NaturalSageLight
                                        else NaturalSurfaceVariant
                                    )
                                    .clickable { onToggleTopic(topic.id) }
                                    .padding(horizontal = 12.dp, vertical = 8.dp)
                                    .testTag("topic_chip_${topic.id}"),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = if (topic.isEnabled) Icons.Filled.CheckCircle else Icons.Filled.Add,
                                    contentDescription = null,
                                    tint = if (topic.isEnabled) NaturalOlivePrimary else NaturalTextMuted,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = topic.name,
                                    style = MaterialTheme.typography.bodyMedium.copy(
                                        fontWeight = if (topic.isEnabled) FontWeight.Bold else FontWeight.Normal,
                                        fontSize = 13.sp
                                    ),
                                    color = if (topic.isEnabled) NaturalOlivePrimary else NaturalTextSecondary
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddTopicDialog) {
        AlertDialog(
            onDismissRequest = { showAddTopicDialog = false },
            title = { Text("Add Scanner Focus Channel", color = NaturalTextPrimary) },
            containerColor = NaturalSurface,
            text = {
                OutlinedTextField(
                    value = newTopicName,
                    onValueChange = { newTopicName = it },
                    placeholder = { Text("E.g. Solid State Battery, Hydrogen, Rewilding", color = NaturalTextMuted) },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NaturalOlivePrimary,
                        unfocusedBorderColor = NaturalBorder
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newTopicName.isNotBlank()) {
                            onAddTopic(newTopicName)
                            newTopicName = ""
                            showAddTopicDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = NaturalOlivePrimary)
                ) {
                    Text("Add", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddTopicDialog = false }) {
                    Text("Cancel", color = NaturalTextSecondary)
                }
            }
        )
    }
}

@Composable
fun StatItem(label: String, value: String, icon: androidx.compose.ui.graphics.vector.ImageVector) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(16.dp))
            .background(Color.White.copy(alpha = 0.12f))
            .padding(horizontal = 14.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = NaturalSageLight,
            modifier = Modifier.size(16.dp)
        )
        Spacer(modifier = Modifier.height(3.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.titleMedium.copy(
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            ),
            color = Color.White
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp),
            color = NaturalSageLight
        )
    }
}

