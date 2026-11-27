package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.*
import com.example.ui.components.*
import com.example.ui.theme.*

@Composable
fun HomeScreen(
    onExploreCourses: () -> Unit,
    onOpenCourseDetail: (String) -> Unit,
    onEnrollCourse: (Course) -> Unit,
    onRequestCallback: (String?) -> Unit,
    onOpenSyllabus: (String) -> Unit,
    onNavigateBootcamp: () -> Unit,
    onNavigateOffline: () -> Unit,
    onNavigateProjects: () -> Unit,
    onNavigateCareer: () -> Unit,
    onOpenUrl: (String) -> Unit,
    onDialPhone: (String) -> Unit
) {
    val popularCourses = remember { CoursesRepository.allCourses.filter { it.isPopular } }
    var activeChatTabIdx by remember { mutableIntStateOf(0) }
    var selectedFacultyIdx by remember { mutableIntStateOf(0) }
    val chatTabs = WebsiteAndCareerRepository.founderChatTabs
    val faculty = WebsiteAndCareerRepository.facultyMembers

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("home_screen_list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        // 1. Hero Bento Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(26.dp))
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(ObsidianSurfaceElevated, Color(0xFF1A0D0E), ObsidianBg)
                        )
                    )
                    .border(1.dp, SparkCrimson.copy(alpha = 0.4f), RoundedCornerShape(26.dp))
                    .padding(20.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            color = SparkCrimson.copy(alpha = 0.22f),
                            shape = RoundedCornerShape(999.dp),
                            border = BorderStroke(1.dp, SparkCrimson.copy(alpha = 0.5f))
                        ) {
                            Text(
                                text = "ADMISSIONS OPEN • 2026 COHORTS",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                            )
                        }
                        Surface(
                            color = CampusMint.copy(alpha = 0.16f),
                            shape = RoundedCornerShape(999.dp)
                        ) {
                            Text(
                                text = "LUCKNOW + LIVE",
                                style = MaterialTheme.typography.labelSmall,
                                color = CampusMint,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                            )
                        }
                    }

                    Text(
                        text = "Master Real Coding.\nBuild Real Startups.",
                        style = MaterialTheme.typography.displayLarge,
                        color = Color.White
                    )
                    Text(
                        text = "Full Stack Engineering, Generative AI Agents, DSA Mastery, Data Analytics & 45-Day Summer Training led directly by Founder & CEO Mr. Rohit Kashyap.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextSecondaryDark
                    )

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        SparkCtaButton(
                            text = "Explore Cohorts",
                            onClick = onExploreCourses,
                            modifier = Modifier.weight(1f),
                            tag = "hero_explore_courses"
                        )
                        OutlinedButton(
                            onClick = { onRequestCallback("Admission Counselling") },
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.3f)),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                            modifier = Modifier
                                .weight(1f)
                                .defaultMinSize(minHeight = 48.dp)
                                .testTag("hero_callback_button")
                        ) {
                            Text("Free Callback", fontWeight = FontWeight.Bold)
                        }
                    }

                    // Bento Highlights Grid
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        HeroMetricTile("₹30 LPA", "Highest Package", AcidLime, Modifier.weight(1f))
                        HeroMetricTile("50+", "Hiring Partners", CampusMint, Modifier.weight(1f))
                        HeroMetricTile("1:15", "Mentor Ratio", SparkOrange, Modifier.weight(1f))
                    }
                }
            }
        }

        // 2. Quick Program Portals (Summer Training, 100-Day Bootcamp, Lucknow Tech Campus, Featured Projects)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    badge = "QUICK LAUNCHPADS",
                    title = "Choose Your Engineering Track"
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    LaunchpadTile(
                        title = "45-Day Summer",
                        subtitle = "5 Tracks • ₹3,999",
                        icon = Icons.Filled.WbSunny,
                        accent = SparkOrange,
                        modifier = Modifier.weight(1f),
                        tag = "launchpad_summer",
                        onClick = { onOpenCourseDetail("summer-training") }
                    )
                    LaunchpadTile(
                        title = "100-Day Bootcamp",
                        subtitle = "11 AM–5 PM Intensive",
                        icon = Icons.Filled.RocketLaunch,
                        accent = SparkRed,
                        modifier = Modifier.weight(1f),
                        tag = "launchpad_bootcamp",
                        onClick = onNavigateBootcamp
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    LaunchpadTile(
                        title = "Lucknow Campus",
                        subtitle = "Indrapuri In-Person",
                        icon = Icons.Filled.LocationCity,
                        accent = CampusMint,
                        modifier = Modifier.weight(1f),
                        tag = "launchpad_offline",
                        onClick = onNavigateOffline
                    )
                    LaunchpadTile(
                        title = "Live Projects",
                        subtitle = "55+ Systems & APIs",
                        icon = Icons.Filled.Terminal,
                        accent = CyanAccent,
                        modifier = Modifier.weight(1f),
                        tag = "launchpad_projects",
                        onClick = onNavigateProjects
                    )
                }
            }
        }

        // 3. Hiring Partners Strip
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = "OUR ALUMNI BUILD AT TOP ENGINEERING TEAMS",
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                HiringPartnersStrip(WebsiteAndCareerRepository.hiringPartners)
            }
        }

        // 4. Popular Cohorts Carousel
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Bottom
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        SectionHeader(
                            badge = "FLAGSHIP COHORTS",
                            title = "Popular Courses & Tracks"
                        )
                    }
                    TextButton(
                        onClick = onExploreCourses,
                        modifier = Modifier.testTag("home_view_all_courses")
                    ) {
                        Text("View All (12)", fontWeight = FontWeight.Bold)
                    }
                }
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    items(popularCourses, key = { it.id }) { course ->
                        HomeCourseCard(
                            course = course,
                            onOpenDetail = { onOpenCourseDetail(course.id) },
                            onEnroll = { onEnrollCourse(course) }
                        )
                    }
                }
            }
        }

        // 5. Founder Mentorship & Interactive Tabs
        item {
            Surface(
                shape = RoundedCornerShape(22.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(
                    modifier = Modifier.padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.rohit_ceo_portrait),
                            contentDescription = "Mr. Rohit Kashyap, Founder & CEO",
                            modifier = Modifier
                                .size(60.dp)
                                .clip(CircleShape)
                                .border(2.dp, SparkOrange, CircleShape),
                            contentScale = ContentScale.Crop
                        )
                        Column {
                            Text("MENTORSHIP THAT MATTERS", style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                            Text("Mr. Rohit Kashyap", style = MaterialTheme.typography.titleLarge)
                            Text("Founder & CEO • TheCodeSpark Technologies", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }

                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(chatTabs.size) { index ->
                            val selected = index == activeChatTabIdx
                            FilterChip(
                                selected = selected,
                                onClick = { activeChatTabIdx = index },
                                label = { Text(chatTabs[index].label) },
                                modifier = Modifier.testTag("founder_tab_$index")
                            )
                        }
                    }

                    val activeTab = chatTabs[activeChatTabIdx]
                    Text(activeTab.heading, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Text(activeTab.paragraph, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        activeTab.messages.forEach { msg ->
                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = if (msg.isLeader) SparkOrange.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surfaceVariant
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Text(
                                        text = msg.sender,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (msg.isLeader) SparkOrange else MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(3.dp))
                                    Text(msg.text, style = MaterialTheme.typography.bodySmall)
                                }
                            }
                        }
                    }
                }
            }
        }

        // 6. Faculty & Industry Mentors Switcher
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    badge = "MEET YOUR MENTORS",
                    title = "Engineers Who Ship Production Systems"
                )
                val currentMentor = faculty[selectedFacultyIdx]
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Image(
                                painter = painterResource(id = currentMentor.photoRes),
                                contentDescription = currentMentor.name,
                                modifier = Modifier
                                    .size(70.dp)
                                    .clip(RoundedCornerShape(16.dp)),
                                contentScale = ContentScale.Crop
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(currentMentor.department.uppercase(), style = MaterialTheme.typography.labelSmall, color = CampusMint)
                                Text(currentMentor.name, style = MaterialTheme.typography.titleLarge)
                                Text(currentMentor.role, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                Text(currentMentor.experience, style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                            }
                        }
                        Text("\"${currentMentor.quote}\"", style = MaterialTheme.typography.bodyMedium)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            items(currentMentor.skills) { skill ->
                                SuggestionChip(onClick = {}, label = { Text(skill, style = MaterialTheme.typography.labelSmall) })
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            faculty.forEachIndexed { idx, member ->
                                FilterChip(
                                    selected = idx == selectedFacultyIdx,
                                    onClick = { selectedFacultyIdx = idx },
                                    label = { Text(member.name.substringBefore(" ")) },
                                    modifier = Modifier.testTag("faculty_chip_$idx")
                                )
                            }
                        }
                    }
                }
            }
        }

        // 7. Student Reviews
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    badge = "STUDENT OUTCOMES",
                    title = "Trusted Across 25,000+ Learners"
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(WebsiteAndCareerRepository.testimonials, key = { it.id }) { rev ->
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.width(290.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Image(
                                        painter = painterResource(id = rev.avatarRes),
                                        contentDescription = rev.name,
                                        modifier = Modifier
                                            .size(44.dp)
                                            .clip(CircleShape),
                                        contentScale = ContentScale.Crop
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(rev.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                        Text("${rev.role} • ${rev.company}", style = MaterialTheme.typography.bodySmall, color = SparkOrange)
                                    }
                                    Surface(color = AcidLime.copy(alpha = 0.2f), shape = RoundedCornerShape(8.dp)) {
                                        Text("★ ${rev.rating}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 6.dp, vertical = 3.dp))
                                    }
                                }
                                Text("\"${rev.text}\"", style = MaterialTheme.typography.bodyMedium, maxLines = 4, overflow = TextOverflow.Ellipsis)
                            }
                        }
                    }
                }
            }
        }

        // 8. YouTube Tutorials
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    badge = "FREE TECH TUTORIALS",
                    title = "Learn on @TheCodeSpark_73"
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(WebsiteAndCareerRepository.youtubeVideos, key = { it.id }) { vid ->
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier
                                .width(270.dp)
                                .clip(RoundedCornerShape(18.dp))
                                .clickable { onOpenUrl(vid.url) }
                                .testTag("youtube_card_${vid.id}")
                        ) {
                            Column {
                                Box(modifier = Modifier.height(140.dp).fillMaxWidth()) {
                                    Image(
                                        painter = painterResource(id = vid.thumbnailRes),
                                        contentDescription = vid.title,
                                        modifier = Modifier.fillMaxSize(),
                                        contentScale = ContentScale.Crop
                                    )
                                    Surface(
                                        color = ObsidianBg.copy(alpha = 0.85f),
                                        shape = RoundedCornerShape(8.dp),
                                        modifier = Modifier
                                            .align(Alignment.BottomEnd)
                                            .padding(8.dp)
                                    ) {
                                        Text(vid.duration, style = MaterialTheme.typography.labelSmall, color = Color.White, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                                    }
                                    Surface(
                                        color = SparkRed,
                                        shape = CircleShape,
                                        modifier = Modifier
                                            .size(44.dp)
                                            .align(Alignment.Center)
                                    ) {
                                        Icon(Icons.Filled.PlayArrow, contentDescription = "Watch on YouTube", tint = Color.White, modifier = Modifier.padding(10.dp))
                                    }
                                }
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(vid.category.uppercase(), style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                                    Text(vid.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
                                    Text("${vid.views} • ${vid.likes}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }

        // 9. Campus Impact Gallery
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    badge = "LUCKNOW TECH CAMPUS",
                    title = "Inside Indrapuri & Gomti Nagar Labs"
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    items(WebsiteAndCareerRepository.galleryItems, key = { it.id }) { gal ->
                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.width(250.dp)
                        ) {
                            Column {
                                Image(
                                    painter = painterResource(id = gal.imageRes),
                                    contentDescription = gal.title,
                                    modifier = Modifier
                                        .height(140.dp)
                                        .fillMaxWidth(),
                                    contentScale = ContentScale.Crop
                                )
                                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text(gal.category.uppercase(), style = MaterialTheme.typography.labelSmall, color = CampusMint)
                                    Text(gal.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text(gal.desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2)
                                }
                            }
                        }
                    }
                }
            }
        }

        // 10. FAQs
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                SectionHeader(
                    badge = "FREQUENTLY ASKED QUESTIONS",
                    title = "Everything You Need to Know"
                )
                FaqAccordionList(faqs = WebsiteAndCareerRepository.faqs)
            }
        }

        // 11. Footer & Admissions Contact Card
        item {
            Surface(
                shape = RoundedCornerShape(24.dp),
                color = ObsidianSurfaceElevated,
                border = BorderStroke(1.dp, ObsidianCardBorder)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text("THECODESPARK TECHNOLOGIES PRIVATE LIMITED", style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                    Text("Ready to Start Your Tech Career?", style = MaterialTheme.typography.headlineMedium, color = Color.White)
                    Text("23-B, Sector C Indrapuri / Gomti Nagar Campus, Lucknow (UP), 462023", style = MaterialTheme.typography.bodySmall, color = TextSecondaryDark)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = { onDialPhone("+917398839769") },
                            colors = ButtonDefaults.buttonColors(containerColor = CampusMint, contentColor = DeepForestSurface),
                            modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("footer_call_button")
                        ) {
                            Icon(Icons.Filled.Call, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("Call Admissions", fontWeight = FontWeight.Bold)
                        }
                        OutlinedButton(
                            onClick = { onOpenUrl("https://wa.me/917398839769") },
                            border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                            modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp).testTag("footer_whatsapp_button")
                        ) {
                            Icon(Icons.Filled.Chat, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("WhatsApp", fontWeight = FontWeight.Bold)
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        TextButton(onClick = { onOpenSyllabus("ignite-1") }) { Text("Full Syllabus PDF", color = AcidLime) }
                        TextButton(onClick = onNavigateCareer) { Text("We're Hiring", color = Color.White) }
                        TextButton(onClick = { onOpenUrl("https://www.instagram.com/thecodespark_73/") }) { Text("Instagram", color = TextSecondaryDark) }
                    }
                }
            }
        }
    }
}

@Composable
private fun HeroMetricTile(value: String, label: String, accent: Color, modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = ObsidianSurface.copy(alpha = 0.9f),
        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.1f)),
        modifier = modifier
    ) {
        Column(modifier = Modifier.padding(10.dp)) {
            Text(value, style = MaterialTheme.typography.titleMedium, color = accent, fontWeight = FontWeight.ExtraBold)
            Text(label, style = MaterialTheme.typography.labelSmall, color = TextSecondaryDark, maxLines = 1)
        }
    }
}

@Composable
private fun LaunchpadTile(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    modifier: Modifier = Modifier,
    tag: String,
    onClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.38f)),
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(tag)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(shape = RoundedCornerShape(12.dp), color = accent.copy(alpha = 0.16f)) {
                Icon(icon, contentDescription = title, tint = accent, modifier = Modifier.padding(9.dp).size(20.dp))
            }
            Column {
                Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, maxLines = 1)
                Text(subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
            }
        }
    }
}

@Composable
private fun HomeCourseCard(
    course: Course,
    onOpenDetail: () -> Unit,
    onEnroll: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .width(292.dp)
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onOpenDetail)
            .testTag("home_course_card_${course.id}")
    ) {
        Column {
            Box(modifier = Modifier.height(148.dp).fillMaxWidth()) {
                Image(
                    painter = painterResource(id = course.posterRes),
                    contentDescription = course.title,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
                Surface(
                    color = if (course.isLive) EmeraldLive else SparkAmber,
                    shape = RoundedCornerShape(999.dp),
                    modifier = Modifier.align(Alignment.TopStart).padding(10.dp)
                ) {
                    Text(
                        text = if (course.isLive) "LIVE COHORT" else "PRE-BOOK",
                        style = MaterialTheme.typography.labelSmall,
                        color = ObsidianBg,
                        fontWeight = FontWeight.ExtraBold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Surface(
                    color = SparkCrimson,
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.align(Alignment.TopEnd).padding(10.dp)
                ) {
                    Text(
                        text = course.discountBadge,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text(course.codeName, style = MaterialTheme.typography.labelMedium, color = SparkOrange, fontWeight = FontWeight.Bold)
                Text(course.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Text("${course.duration} • ${course.modulesCount}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("₹${course.price}", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold, color = SparkOrange)
                    Text(
                        "₹${course.originalPrice}",
                        style = MaterialTheme.typography.bodySmall.copy(textDecoration = TextDecoration.LineThrough),
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(
                        onClick = onOpenDetail,
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                    ) {
                        Text("Syllabus")
                    }
                    Button(
                        onClick = onEnroll,
                        colors = ButtonDefaults.buttonColors(containerColor = SparkCrimson),
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                    ) {
                        Text(if (course.isComingSoon) "Pre-Book" else "Enroll", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
