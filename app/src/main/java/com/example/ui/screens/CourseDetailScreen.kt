package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.data.*
import com.example.ui.components.SectionHeader
import com.example.ui.components.SparkCtaButton
import com.example.ui.theme.*

@Composable
fun CourseDetailScreen(
    courseId: String,
    onBack: () -> Unit,
    onSwitchCourse: (String) -> Unit,
    onEnrollCourse: (Course) -> Unit,
    onOpenSyllabus: (String) -> Unit,
    onRequestCallback: (String?) -> Unit
) {
    if (courseId == "summer-training") {
        val course = CoursesRepository.findById("summer-training")
        SummerTrainingScreen(
            course = course,
            onBack = onBack,
            onEnroll = { onEnrollCourse(course) },
            onRequestCallback = { onRequestCallback("45-Day Summer Industrial Training") },
            onOpenSyllabus = { onOpenSyllabus("summer-training") }
        )
        return
    }

    val course = remember(courseId) { CoursesRepository.findById(courseId) }
    val allCourses = remember { CoursesRepository.allCourses }
    var expandedModuleId by remember(courseId) { mutableStateOf<Int?>(course.modules.firstOrNull()?.id) }
    var ignite2SubTab by remember { mutableStateOf("syllabus") } // syllabus | products | dsajava
    var selectedDsaTopicId by remember { mutableIntStateOf(1) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("course_detail_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Quick Top Bar + Cohort Switcher
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    TextButton(onClick = onBack, modifier = Modifier.testTag("course_detail_back")) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("All Courses")
                    }
                    TextButton(onClick = { onOpenSyllabus(course.id) }) {
                        Icon(Icons.Filled.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Syllabus PDF")
                    }
                }

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(allCourses, key = { it.id }) { item ->
                        FilterChip(
                            selected = item.id == course.id,
                            onClick = { onSwitchCourse(item.id) },
                            label = { Text(item.codeName) },
                            modifier = Modifier.testTag("switch_cohort_${item.id}")
                        )
                    }
                }
            }
        }

        // Hero Banner & Pricing Card
        item {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, SparkOrange.copy(alpha = 0.45f))
            ) {
                Column {
                    Image(
                        painter = painterResource(id = course.posterRes),
                        contentDescription = course.title,
                        modifier = Modifier.height(190.dp).fillMaxWidth(),
                        contentScale = ContentScale.Crop
                    )
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(course.kicker, style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                        Text(course.title, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
                        Text(course.subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("₹${course.price}", style = MaterialTheme.typography.headlineLarge, color = SparkOrange, fontWeight = FontWeight.ExtraBold)
                            Text("₹${course.originalPrice}", style = MaterialTheme.typography.titleMedium.copy(textDecoration = TextDecoration.LineThrough), color = MaterialTheme.colorScheme.onSurfaceVariant)
                            Surface(color = SparkCrimson, shape = RoundedCornerShape(8.dp)) {
                                Text(course.discountBadge, style = MaterialTheme.typography.labelSmall, color = Color.White, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                            }
                        }

                        Text("Promo code SPARK10 gives extra 10% instant discount!", style = MaterialTheme.typography.labelSmall, color = CampusMint)

                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            SparkCtaButton(
                                text = if (course.isComingSoon) "Pre-Book Cohort" else "Enroll Now",
                                onClick = { onEnrollCourse(course) },
                                modifier = Modifier.weight(1f),
                                tag = "detail_enroll_button"
                            )
                            OutlinedButton(
                                onClick = { onRequestCallback(course.codeName) },
                                modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                            ) {
                                Text("Counselor Call")
                            }
                        }
                    }
                }
            }
        }

        // Prerequisites & Highlights
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("COHORT OVERVIEW", style = MaterialTheme.typography.labelSmall, color = CampusMint)
                    Text("Instructor: ${course.instructorName}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text("Schedule: ${course.prerequisites.schedule} • ${course.prerequisites.language} • ${course.prerequisites.classType}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                    course.prerequisites.highlights.forEach { hl ->
                        Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = CampusMint, modifier = Modifier.size(16.dp))
                            Text(hl, style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }

        // Special tabs for IGNITE 2.0 (Products & DSA Java) or IGNITE 3.0 Capstones
        if (course.productsBreakdown.isNotEmpty() || course.dsaJavaCohort != null) {
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(selected = ignite2SubTab == "syllabus", onClick = { ignite2SubTab = "syllabus" }, label = { Text("9 Master Episodes") })
                    }
                    if (course.productsBreakdown.isNotEmpty()) {
                        item {
                            FilterChip(selected = ignite2SubTab == "products", onClick = { ignite2SubTab = "products" }, label = { Text("Loveable Ai + Pixxo") })
                        }
                    }
                    if (course.dsaJavaCohort != null) {
                        item {
                            FilterChip(selected = ignite2SubTab == "dsajava", onClick = { ignite2SubTab = "dsajava" }, label = { Text("DSA Java Cohort 3.0") })
                        }
                    }
                }
            }
        }

        if (ignite2SubTab == "products" && course.productsBreakdown.isNotEmpty()) {
            items(course.productsBreakdown, key = { it.id }) { prod ->
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, CyanAccent.copy(alpha = 0.45f))
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(prod.badge, style = MaterialTheme.typography.labelSmall, color = CyanAccent)
                        Text(prod.name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
                        Text(prod.tagline, style = MaterialTheme.typography.titleSmall, color = SparkOrange)
                        Text(prod.description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(prod.techStack) { tech ->
                                SuggestionChip(onClick = {}, label = { Text(tech, style = MaterialTheme.typography.labelSmall) })
                            }
                        }
                        prod.modules.forEach { pm ->
                            Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(12.dp)) {
                                Column(modifier = Modifier.fillMaxWidth().padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text("${pm.number}. ${pm.title}", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    pm.items.forEach { item ->
                                        Text("• $item", style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else if (ignite2SubTab == "dsajava" && course.dsaJavaCohort != null) {
            val dsa = course.dsaJavaCohort
            item {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    SectionHeader(badge = "COHORT 3.0", title = dsa.title, subtitle = dsa.subtitle)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(dsa.topics, key = { it.id }) { topic ->
                            FilterChip(
                                selected = selectedDsaTopicId == topic.id,
                                onClick = { selectedDsaTopicId = topic.id },
                                label = { Text(topic.badge) }
                            )
                        }
                    }
                    val activeTopic = dsa.topics.firstOrNull { it.id == selectedDsaTopicId } ?: dsa.topics.first()
                    Surface(
                        shape = RoundedCornerShape(18.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(activeTopic.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text(activeTopic.concepts.joinToString(" • "), style = MaterialTheme.typography.bodySmall, color = SparkOrange)
                            activeTopic.problems.forEach { prob ->
                                Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(12.dp)) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text("${prob.id}. ${prob.problem}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                            Text("Pattern: ${prob.pattern}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                        Surface(
                                            color = when (prob.difficulty) {
                                                "Hard" -> SparkRed.copy(alpha = 0.2f)
                                                "Medium" -> SparkAmber.copy(alpha = 0.2f)
                                                else -> CampusMint.copy(alpha = 0.2f)
                                            },
                                            shape = RoundedCornerShape(8.dp)
                                        ) {
                                            Text(prob.difficulty, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            // Default Syllabus Modules Accordion
            item {
                SectionHeader(badge = "CURRICULUM SYLLABUS", title = "${course.modules.size} Structured Modules")
            }
            items(course.modules, key = { it.id }) { mod ->
                val isExpanded = expandedModuleId == mod.id
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, if (isExpanded) SparkOrange.copy(alpha = 0.6f) else MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { expandedModuleId = if (isExpanded) null else mod.id }
                        .testTag("course_module_${mod.id}")
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(mod.name, style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                                Text(mod.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            }
                            Icon(
                                imageVector = if (isExpanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
                                contentDescription = null,
                                tint = SparkOrange
                            )
                        }
                        AnimatedVisibility(visible = isExpanded) {
                            Column(modifier = Modifier.padding(top = 10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Text(mod.desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp))
                                mod.topics.forEach { t ->
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.Top) {
                                        Icon(Icons.Filled.Check, contentDescription = null, tint = CampusMint, modifier = Modifier.size(16.dp))
                                        Text(t, style = MaterialTheme.typography.bodyMedium)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // IGNITE 3.0 6 Capstones Section
        if (course.capstonesBreakdown.isNotEmpty()) {
            item {
                SectionHeader(badge = "PORTFOLIO CAPSTONES", title = "6 Real Industry Analytics Projects")
            }
            items(course.capstonesBreakdown, key = { it.id }) { cap ->
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(cap.domain.uppercase(), style = MaterialTheme.typography.labelSmall, color = CampusMint)
                        Text(cap.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(cap.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(cap.tools) { tool ->
                                SuggestionChip(onClick = {}, label = { Text(tool, style = MaterialTheme.typography.labelSmall) })
                            }
                        }
                        cap.deliverables.forEach { del ->
                            Text("✓ $del", style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
        }

        // Comparison Matrix
        course.comparisonPoints?.let { cmp ->
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("THECODESPARK DIFFERENCE", style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                        cmp.positive.forEach { p ->
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = CampusMint, modifier = Modifier.size(18.dp))
                                Text(p, style = MaterialTheme.typography.bodyMedium)
                            }
                        }
                        HorizontalDivider()
                        cmp.negative.forEach { n ->
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Filled.Cancel, contentDescription = null, tint = SparkRed, modifier = Modifier.size(18.dp))
                                Text(n, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }
    }
}
