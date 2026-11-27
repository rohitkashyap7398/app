package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.Course
import com.example.data.SummerTrainingRepository
import com.example.ui.components.HeroGradientBanner
import com.example.ui.components.SectionHeader
import com.example.ui.components.SparkCtaButton
import com.example.ui.theme.*

@Composable
fun SummerTrainingScreen(
    course: Course,
    onBack: () -> Unit,
    onEnroll: () -> Unit,
    onRequestCallback: () -> Unit,
    onOpenSyllabus: () -> Unit
) {
    val tracks = SummerTrainingRepository.tracks
    var selectedTrackId by remember { mutableStateOf(tracks.first().id) }
    val activeTrack = tracks.first { it.id == selectedTrackId }
    var selectedModeId by remember { mutableStateOf("offline") }
    var selectedBatchIdx by remember { mutableIntStateOf(0) }
    var expandedModuleId by remember { mutableStateOf<Int?>(1) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("summer_training_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = onBack) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Back")
                }
                TextButton(onClick = onOpenSyllabus) {
                    Icon(Icons.Filled.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("45-Day Syllabus PDF")
                }
            }
        }

        // Hero Banner
        item {
            HeroGradientBanner(
                badge = "45 DAYS INDUSTRIAL SUMMER TRAINING • LUCKNOW + ONLINE",
                title = "5 Tech Tracks, GenAI & Live Hosted Projects",
                subtitle = "Graduate with 2 Minor + 1 Major Live Hosted Project (1-Year Free Hosting), Hardbound University Report, NOC Letter & Dual QR-Verified Certificates at ₹3,999.",
                accent = SparkOrange
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    SparkCtaButton(text = "Reserve Seat (₹3,999)", onClick = onEnroll, modifier = Modifier.weight(1f), tag = "summer_enroll_cta")
                    OutlinedButton(
                        onClick = onRequestCallback,
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                    ) {
                        Text("NOC & Group Info")
                    }
                }
            }
        }

        // 5 Track Selector & Details
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    badge = "PICK YOUR SPECIALIZATION",
                    title = "5 Industry-Upgraded Summer Tracks"
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(tracks, key = { it.id }) { t ->
                        FilterChip(
                            selected = t.id == selectedTrackId,
                            onClick = { selectedTrackId = t.id },
                            label = { Text(t.shortName) },
                            modifier = Modifier.testTag("summer_track_${t.id}")
                        )
                    }
                }

                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, SparkOrange.copy(alpha = 0.5f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(activeTrack.badge, style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                        Text(activeTrack.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                        Text("Ideal for: ${activeTrack.idealFor}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(activeTrack.stack) { tech ->
                                SuggestionChip(onClick = {}, label = { Text(tech, style = MaterialTheme.typography.labelSmall) })
                            }
                        }

                        Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(14.dp)) {
                            Column(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("2 MINOR LIVE PROJECTS", style = MaterialTheme.typography.labelSmall, color = CampusMint)
                                activeTrack.minorProjects.forEach { mp ->
                                    Text("• $mp", style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }

                        Surface(color = SparkCrimson.copy(alpha = 0.12f), shape = RoundedCornerShape(14.dp), border = BorderStroke(1.dp, SparkCrimson.copy(alpha = 0.35f))) {
                            Column(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text("MAJOR CAPSTONE PROJECT", style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                                Text(activeTrack.majorProject.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(activeTrack.majorProject.desc, style = MaterialTheme.typography.bodySmall)
                                activeTrack.majorProject.deliverables.forEach { d ->
                                    Text("✓ $d", style = MaterialTheme.typography.bodySmall, fontWeight = FontWeight.Medium)
                                }
                            }
                        }

                        activeTrack.dayPlan.forEach { sprint ->
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.Top) {
                                Surface(color = SparkOrange.copy(alpha = 0.16f), shape = RoundedCornerShape(8.dp)) {
                                    Text(sprint.days, style = MaterialTheme.typography.labelSmall, color = SparkOrange, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                                }
                                Column {
                                    Text(sprint.phase, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(sprint.details, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }

        // 5-Phase 45-Day Roadmap
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(badge = "DAY 01 TO DAY 45", title = "5-Phase Execution Roadmap")
                SummerTrainingRepository.roadmapPhases.forEach { phase ->
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("${phase.step} • ${phase.days}", style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                            Text(phase.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(phase.summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            phase.outcomes.forEach { o -> Text("✓ $o", style = MaterialTheme.typography.bodySmall, color = CampusMint) }
                        }
                    }
                }
            }
        }

        // Training Mode & Batch Slot Selector
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(badge = "MODES & BATCH TIMINGS", title = "Offline Lucknow Campus & Live Online")
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    SummerTrainingRepository.trainingModes.forEach { mode ->
                        FilterChip(
                            selected = selectedModeId == mode.id,
                            onClick = { selectedModeId = mode.id },
                            label = { Text(if (mode.id == "offline") "Lucknow Campus" else "Live Online") }
                        )
                    }
                }
                val activeMode = SummerTrainingRepository.trainingModes.first { it.id == selectedModeId }
                Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surface, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(activeMode.badge, style = MaterialTheme.typography.labelSmall, color = CampusMint)
                        Text(activeMode.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(activeMode.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        activeMode.points.forEach { pt -> Text("• $pt", style = MaterialTheme.typography.bodySmall) }
                    }
                }

                Text("Select Preferred Lab Slot", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                SummerTrainingRepository.batchTimings.forEachIndexed { idx, slot ->
                    val chosen = idx == selectedBatchIdx
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (chosen) SparkOrange.copy(alpha = 0.14f) else MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, if (chosen) SparkOrange else MaterialTheme.colorScheme.outline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { selectedBatchIdx = idx }
                            .testTag("summer_slot_$idx")
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(slot.slot, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(slot.mode, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Text(slot.time, style = MaterialTheme.typography.labelMedium, color = SparkOrange, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }

        // Deliverables Kit & QR Certificate Card
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(badge = "INCLUDED IN ₹3,999", title = "6 Guaranteed Industrial Deliverables")
                SummerTrainingRepository.deliverablesKit.forEach { item ->
                    Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surface, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                        Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(item.tag, style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                            Text(item.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text(item.desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }

        // Eligibility Matrix
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(badge = "UNIVERSITY NOC COMPLIANT", title = "Eligibility & College Formats")
                SummerTrainingRepository.eligibilityMatrix.forEach { el ->
                    Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
                        Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(el.degree, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            Text("Branches: ${el.branches} • ${el.years}", style = MaterialTheme.typography.bodySmall)
                            Text(el.compliance, style = MaterialTheme.typography.labelSmall, color = CampusMint)
                        }
                    }
                }
            }
        }

        // 7-Module Summer Curriculum
        item {
            SectionHeader(badge = "7-MODULE SYLLABUS", title = "Detailed 45-Day Curriculum")
        }
        items(course.modules, key = { it.id }) { mod ->
            val isExpanded = expandedModuleId == mod.id
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, if (isExpanded) SparkOrange else MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).clickable {
                    expandedModuleId = if (isExpanded) null else mod.id
                }
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(mod.name, style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                            Text(mod.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        }
                        Icon(if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore, contentDescription = null)
                    }
                    AnimatedVisibility(visible = isExpanded) {
                        Column(modifier = Modifier.padding(top = 8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(mod.desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            mod.topics.forEach { t -> Text("✓ $t", style = MaterialTheme.typography.bodySmall) }
                        }
                    }
                }
            }
        }
    }
}
