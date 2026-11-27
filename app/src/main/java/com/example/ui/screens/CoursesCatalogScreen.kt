package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.Course
import com.example.data.CoursesRepository
import com.example.ui.components.HeroGradientBanner
import com.example.ui.theme.*

@Composable
fun CoursesCatalogScreen(
    onOpenCourseDetail: (String) -> Unit,
    onEnrollCourse: (Course) -> Unit,
    onOpenSyllabus: (String) -> Unit
) {
    val allCourses = remember { CoursesRepository.allCourses }
    var searchQuery by remember { mutableStateOf("") }
    var activeFilter by remember { mutableStateOf("All") }
    val filters = listOf("All", "Live Now", "AI & GenAI", "Java & DSA", "Data & Trading", "Training")

    val filtered = remember(searchQuery, activeFilter, allCourses) {
        allCourses.filter { c ->
            val matchesQuery = searchQuery.isBlank() ||
                c.title.contains(searchQuery, true) ||
                c.codeName.contains(searchQuery, true) ||
                c.tags.any { it.contains(searchQuery, true) }
            val matchesFilter = when (activeFilter) {
                "Live Now" -> c.isLive
                "AI & GenAI" -> c.id in listOf("ignite-1", "ignite-2", "ai-agents", "dev-toolkit")
                "Java & DSA" -> c.id in listOf("ignite-2", "ignite-4")
                "Data & Trading" -> c.id in listOf("ignite-3", "trading-mastery")
                "Training" -> c.id in listOf("summer-training", "winter-training", "internship-training", "ignite-6")
                else -> true
            }
            matchesQuery && matchesFilter
        }
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("courses_catalog_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            HeroGradientBanner(
                badge = "12 PRODUCTION COHORTS",
                title = "All Tech Programs & Industrial Trainings",
                subtitle = "Filter by live cohorts, Generative AI, Java & DSA, Data Analytics, Trading Pro, or 45-Day Summer Training.",
                accent = SparkOrange
            )
        }

        item {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                placeholder = { Text("Search IGNITE 1.0, Summer, AI Agents, DSA...") },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("courses_search_input")
            )
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(filters) { f ->
                    FilterChip(
                        selected = activeFilter == f,
                        onClick = { activeFilter = f },
                        label = { Text(f) },
                        modifier = Modifier.testTag("courses_filter_$f")
                    )
                }
            }
        }

        if (filtered.isEmpty()) {
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(Icons.Filled.SearchOff, contentDescription = null, modifier = Modifier.size(36.dp), tint = SparkOrange)
                        Text("No matching cohorts found", style = MaterialTheme.typography.titleMedium)
                        TextButton(onClick = { searchQuery = ""; activeFilter = "All" }) {
                            Text("Reset Filters")
                        }
                    }
                }
            }
        } else {
            items(filtered, key = { it.id }) { course ->
                CatalogCourseRowCard(
                    course = course,
                    onOpenDetail = { onOpenCourseDetail(course.id) },
                    onEnroll = { onEnrollCourse(course) },
                    onOpenSyllabus = { onOpenSyllabus(course.id) }
                )
            }
        }
    }
}

@Composable
private fun CatalogCourseRowCard(
    course: Course,
    onOpenDetail: () -> Unit,
    onEnroll: () -> Unit,
    onOpenSyllabus: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onOpenDetail)
            .testTag("catalog_course_${course.id}")
    ) {
        Column {
            Box(modifier = Modifier.height(170.dp).fillMaxWidth()) {
                Image(
                    painter = painterResource(id = course.posterRes),
                    contentDescription = course.title,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Surface(
                        color = if (course.isLive) EmeraldLive else SparkAmber,
                        shape = RoundedCornerShape(999.dp)
                    ) {
                        Text(
                            text = course.statusText,
                            style = MaterialTheme.typography.labelSmall,
                            color = ObsidianBg,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                        )
                    }
                    Surface(color = SparkCrimson, shape = RoundedCornerShape(8.dp)) {
                        Text(
                            text = course.discountBadge,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 5.dp)
                        )
                    }
                }
            }

            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(course.kicker, style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                Text(course.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                Text(course.subtitle, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 3, overflow = TextOverflow.Ellipsis)

                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(course.tags) { tag ->
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            Text(tag, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text("${course.duration} • ${course.hours}", style = MaterialTheme.typography.labelSmall, color = CampusMint)
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("₹${course.price}", style = MaterialTheme.typography.headlineMedium, color = SparkOrange, fontWeight = FontWeight.ExtraBold)
                            Text("₹${course.originalPrice}", style = MaterialTheme.typography.bodySmall.copy(textDecoration = TextDecoration.LineThrough), color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                    TextButton(onClick = onOpenSyllabus) {
                        Icon(Icons.Filled.PictureAsPdf, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Syllabus")
                    }
                }

                Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(
                        onClick = onOpenDetail,
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                    ) {
                        Text("Explore Modules")
                    }
                    Button(
                        onClick = onEnroll,
                        colors = ButtonDefaults.buttonColors(containerColor = SparkCrimson),
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                    ) {
                        Text(if (course.isComingSoon) "Pre-Book Seat" else "Enroll Now", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
