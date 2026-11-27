package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.WebsiteAndCareerRepository
import com.example.ui.components.SectionHeader
import com.example.ui.components.SparkCtaButton
import com.example.ui.theme.*

@Composable
fun OfflineCampusScreen(
    onApplyOffline: () -> Unit,
    onRequestCallback: () -> Unit,
    onDialCampus: (String) -> Unit
) {
    var activeCategory by remember { mutableStateOf("all") }
    var activeDiffIdx by remember { mutableIntStateOf(0) }
    val tracks = WebsiteAndCareerRepository.offlineTracks.filter {
        activeCategory == "all" || it.category == activeCategory
    }
    val diffSheets = WebsiteAndCareerRepository.differenceSheets

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("offline_campus_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // 1. Emerald Mint Hero Frame
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(DeepForestSurface, DeepForest, ObsidianBg)
                        )
                    )
                    .border(1.dp, CampusMint.copy(alpha = 0.45f), RoundedCornerShape(24.dp))
            ) {
                Column {
                    Image(
                        painter = painterResource(id = R.drawable.campus_auditorium),
                        contentDescription = "Indrapuri / Gomti Nagar Lucknow Tech Campus",
                        modifier = Modifier.height(175.dp).fillMaxWidth(),
                        contentScale = ContentScale.Crop
                    )
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Surface(color = CampusMint.copy(alpha = 0.18f), shape = RoundedCornerShape(999.dp)) {
                            Text(
                                "LUCKNOW ON-CAMPUS • IN-PERSON ENGINEERING",
                                style = MaterialTheme.typography.labelSmall,
                                color = CampusMint,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }
                        Text("Indrapuri / Gomti Nagar Lucknow Tech Campus", style = MaterialTheme.typography.headlineMedium, color = Color.White, fontWeight = FontWeight.ExtraBold)
                        Text("Daily in-person lab mentorship, live debugging battles, small-batch classrooms & direct founder reviews.", style = MaterialTheme.typography.bodyMedium, color = TextSecondaryDark)

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Surface(color = CampusMint.copy(alpha = 0.14f), shape = RoundedCornerShape(10.dp)) {
                                Text("25,000+ Community", style = MaterialTheme.typography.labelSmall, color = CampusMint, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                            }
                            Surface(color = CampusMint.copy(alpha = 0.14f), shape = RoundedCornerShape(10.dp)) {
                                Text("10+ Live Projects", style = MaterialTheme.typography.labelSmall, color = CampusMint, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                            SparkCtaButton(
                                text = "Apply Offline Batch",
                                onClick = onApplyOffline,
                                containerColor = CampusMint,
                                contentColor = DeepForestSurface,
                                modifier = Modifier.weight(1f),
                                tag = "offline_apply_cta"
                            )
                            OutlinedButton(
                                onClick = onRequestCallback,
                                border = BorderStroke(1.dp, CampusMint.copy(alpha = 0.5f)),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                                modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                            ) {
                                Text("Visit Campus")
                            }
                        }
                    }
                }
            }
        }

        // 2. Classroom Programs Filter
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(badge = "ON-CAMPUS TRACKS", title = "Focused Distraction-Free Labs", accentColor = CampusMint)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(listOf("all" to "All Tracks", "web" to "Web + GenAI", "python" to "Data Science", "java" to "Java & Placement")) { (id, label) ->
                        FilterChip(
                            selected = activeCategory == id,
                            onClick = { activeCategory = id },
                            label = { Text(label) }
                        )
                    }
                }
                tracks.forEach { track ->
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.padding(top = 8.dp)
                    ) {
                        Column {
                            Image(
                                painter = painterResource(id = track.imageRes),
                                contentDescription = track.title,
                                modifier = Modifier.height(135.dp).fillMaxWidth(),
                                contentScale = ContentScale.Crop
                            )
                            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(track.badge, style = MaterialTheme.typography.labelSmall, color = CampusMint)
                                Text(track.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                                Text(track.desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text("Mentors: ${track.mentors}", style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                            }
                        }
                    }
                }
            }
        }

        // 3. TheCodeSpark Difference Interactive Sheets
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(badge = "WHY IN-CAMPUS", title = "Built Around Live Studio Execution", accentColor = CampusMint)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(diffSheets.size) { idx ->
                        FilterChip(
                            selected = activeDiffIdx == idx,
                            onClick = { activeDiffIdx = idx },
                            label = { Text(diffSheets[idx].title) }
                        )
                    }
                }
                val sheet = diffSheets[activeDiffIdx]
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, CampusMint.copy(alpha = 0.4f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Image(
                            painter = painterResource(id = sheet.imageRes),
                            contentDescription = sheet.title,
                            modifier = Modifier.height(145.dp).fillMaxWidth().clip(RoundedCornerShape(12.dp)),
                            contentScale = ContentScale.Crop
                        )
                        Text(sheet.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(sheet.desc, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        sheet.points.forEach { pt ->
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = CampusMint, modifier = Modifier.size(16.dp))
                                Text(pt, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
        }

        // 4. 5-Step Offline Journey
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(badge = "STEP BY STEP", title = "Your 5-Stage Campus Transformation", accentColor = CampusMint)
                WebsiteAndCareerRepository.campusJourneySteps.forEach { step ->
                    Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
                        Row(modifier = Modifier.fillMaxWidth().padding(14.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Surface(color = CampusMint, shape = RoundedCornerShape(10.dp)) {
                                Text(step.num, style = MaterialTheme.typography.titleMedium, color = DeepForestSurface, fontWeight = FontWeight.ExtraBold, modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp))
                            }
                            Column {
                                Text(step.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(step.desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }

        // 5. Visit Campus Contact Card
        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = DeepForestSurface,
                border = BorderStroke(1.dp, CampusMint.copy(alpha = 0.45f))
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("PLAN YOUR FREE CAMPUS DEMO", style = MaterialTheme.typography.labelSmall, color = CampusMint)
                    Text("23-B, Sector C Indrapuri / Gomti Nagar, Lucknow (UP) - 462023", style = MaterialTheme.typography.titleMedium, color = Color.White, fontWeight = FontWeight.Bold)
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = { onDialCampus("+917398839769") },
                            colors = ButtonDefaults.buttonColors(containerColor = CampusMint, contentColor = DeepForestSurface),
                            modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                        ) {
                            Text("Call Campus Desk", fontWeight = FontWeight.Bold)
                        }
                        OutlinedButton(
                            onClick = onRequestCallback,
                            border = BorderStroke(1.dp, CampusMint),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                            modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                        ) {
                            Text("Book Demo Visit")
                        }
                    }
                }
            }
        }
    }
}
