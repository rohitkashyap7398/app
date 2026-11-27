package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.WebsiteAndCareerRepository
import com.example.ui.components.HeroGradientBanner
import com.example.ui.components.SectionHeader
import com.example.ui.components.SparkCtaButton
import com.example.ui.theme.*

@Composable
fun BootcampScreen(
    onApplyNow: () -> Unit,
    onRequestCallback: () -> Unit,
    onViewSyllabus: () -> Unit
) {
    var selectedModuleIdx by remember { mutableIntStateOf(0) }
    var selectedProjectIdx by remember { mutableIntStateOf(0) }
    var selectedFaqIdx by remember { mutableIntStateOf(0) }

    val modules = WebsiteAndCareerRepository.bootcampModules
    val projects = WebsiteAndCareerRepository.bootcampProjects
    val alumni = WebsiteAndCareerRepository.placedAlumni
    val mentors = WebsiteAndCareerRepository.facultyMembers
    val bootcampFaqs = listOf(
        "Do I need prior coding experience for the 100-Day Bootcamp?" to
            "Basic programming familiarity helps you get the most out of our daily 11 AM–5 PM intensive sprints, moving from frontend foundations to AWS & System Design.",
        "What career & placement support is included?" to
            "Weekly mock interviews, 1-on-1 resume & GitHub reviews, aptitude drills & direct referrals across 300+ hiring partners.",
        "How much time does the Intensive Training take daily?" to
            "Structured 11 AM to 5 PM full-time execution with live lectures, build challenges & mentor PR reviews.",
        "What happens if I get stuck on bugs?" to
            "Mentors host live doubt rooms, PR walkthroughs & 1-on-1 debugging sessions throughout the cohort."
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("bootcamp_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // 1. Editorial Hero
        item {
            HeroGradientBanner(
                badge = "TCS / INTENSIVE TRAINING • 100 DAYS • 11 AM – 5 PM",
                title = "From Zero Excuses to Production Software Engineer.",
                subtitle = "100 days of disciplined studio coding in Lucknow & Live Online. Ship 4 enterprise projects, master DevOps & System Design, and defend your architecture in front of hiring panels.",
                accent = SparkRed
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    SparkCtaButton(
                        text = "Apply for Batch",
                        onClick = onApplyNow,
                        containerColor = SparkRed,
                        modifier = Modifier.weight(1f),
                        tag = "bootcamp_apply_cta"
                    )
                    OutlinedButton(
                        onClick = onViewSyllabus,
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                    ) {
                        Text("Syllabus PDF", fontWeight = FontWeight.Bold)
                    }
                }
            }
        }

        // 2. Bootcamp Stats Grid
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                BootcampStatCard("₹30 LPA", "Highest Package", AcidLime, Modifier.weight(1f))
                BootcampStatCard("300+", "Hiring Partners", CampusMint, Modifier.weight(1f))
                BootcampStatCard("100 Days", "11 AM–5 PM Rigor", SparkOrange, Modifier.weight(1f))
            }
        }

        // 3. Alumni Placements Carousel
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(badge = "VERIFIED OUTCOMES", title = "Alumni Cracking Top Product Teams", accentColor = SparkRed)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(alumni) { alum ->
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.width(210.dp)
                        ) {
                            Column {
                                Image(
                                    painter = painterResource(id = alum.photoRes),
                                    contentDescription = alum.name,
                                    modifier = Modifier.height(140.dp).fillMaxWidth(),
                                    contentScale = ContentScale.Crop
                                )
                                Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Text(alum.packageLpa, style = MaterialTheme.typography.titleMedium, color = SparkRed, fontWeight = FontWeight.ExtraBold)
                                    Text(alum.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text("Placed at ${alum.company}", style = MaterialTheme.typography.labelSmall, color = CampusMint)
                                }
                            }
                        }
                    }
                }
            }
        }

        // 4. 5-Module Curriculum Explorer
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(badge = "100-DAY BLUEPRINT", title = "5-Stage Engineering Curriculum", accentColor = SparkRed)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(modules.size) { idx ->
                        FilterChip(
                            selected = idx == selectedModuleIdx,
                            onClick = { selectedModuleIdx = idx },
                            label = { Text(modules[idx].label) },
                            modifier = Modifier.testTag("bootcamp_module_tab_$idx")
                        )
                    }
                }
                val mod = modules[selectedModuleIdx]
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, SparkRed.copy(alpha = 0.45f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(mod.code, style = MaterialTheme.typography.labelSmall, color = SparkRed)
                            Text("${mod.duration} • ${mod.projects}", style = MaterialTheme.typography.labelSmall, color = CampusMint)
                        }
                        Text(mod.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                        Text(mod.desc, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        mod.subtopics.forEach { st -> Text("• $st", style = MaterialTheme.typography.bodySmall) }
                        HorizontalDivider()
                        Text(mod.dbTitle, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = SparkOrange)
                        mod.dbPoints.forEach { pt -> Text("✓ $pt", style = MaterialTheme.typography.bodySmall) }
                    }
                }
            }
        }

        // 5. 4 Real Production Projects Spotlight
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(badge = "JURY-DEFENDED BUILDS", title = "4 Production Systems You Will Ship", accentColor = SparkOrange)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(projects.size) { idx ->
                        FilterChip(
                            selected = idx == selectedProjectIdx,
                            onClick = { selectedProjectIdx = idx },
                            label = { Text(projects[idx].repoTag) }
                        )
                    }
                }
                val proj = projects[selectedProjectIdx]
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = ObsidianSurfaceElevated,
                    border = BorderStroke(1.dp, ObsidianCardBorder)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(proj.heading.uppercase(), style = MaterialTheme.typography.labelSmall, color = AcidLime)
                        Text(proj.title, style = MaterialTheme.typography.titleLarge, color = Color.White, fontWeight = FontWeight.ExtraBold)
                        Text(proj.stack, style = MaterialTheme.typography.labelMedium, color = SparkOrange)
                        Text(proj.desc, style = MaterialTheme.typography.bodyMedium, color = TextSecondaryDark)
                        Surface(color = CampusMint.copy(alpha = 0.16f), shape = RoundedCornerShape(8.dp)) {
                            Text(proj.footer, style = MaterialTheme.typography.labelSmall, color = CampusMint, modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp))
                        }
                    }
                }
            }
        }

        // 6. Mentors Row
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(badge = "LEADERSHIP & MENTORS", title = "Daily Studio Guidance")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    items(mentors, key = { it.id }) { m ->
                        Surface(
                            shape = RoundedCornerShape(16.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.width(210.dp)
                        ) {
                            Row(modifier = Modifier.padding(12.dp), horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                Image(
                                    painter = painterResource(id = m.photoRes),
                                    contentDescription = m.name,
                                    modifier = Modifier.size(48.dp).clip(CircleShape),
                                    contentScale = ContentScale.Crop
                                )
                                Column {
                                    Text(m.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(m.role, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2)
                                }
                            }
                        }
                    }
                }
            }
        }

        // 7. Bootcamp FAQs & Callback CTA
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(badge = "BOOTCAMP QUESTIONS", title = "Clarity Before Day 1")
                bootcampFaqs.forEachIndexed { idx, (q, a) ->
                    val open = selectedFaqIdx == idx
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, if (open) SparkRed else MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth().clickable { selectedFaqIdx = if (open) -1 else idx }
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(q, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                                Icon(if (open) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore, contentDescription = null)
                            }
                            AnimatedVisibility(visible = open) {
                                Text(a, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.padding(top = 8.dp))
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))
                SparkCtaButton(
                    text = "Book 1-on-1 Bootcamp Counselling",
                    onClick = onRequestCallback,
                    containerColor = SparkRed,
                    modifier = Modifier.fillMaxWidth(),
                    tag = "bootcamp_callback_cta"
                )
            }
        }
    }
}

@Composable
private fun BootcampStatCard(value: String, label: String, color: Color, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(value, style = MaterialTheme.typography.titleLarge, color = color, fontWeight = FontWeight.ExtraBold)
            Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}
