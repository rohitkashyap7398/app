package com.example.ui.screens

import androidx.activity.compose.BackHandler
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
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.ClassroomCourse
import com.example.data.WebsiteAndCareerRepository
import com.example.ui.ClassroomState
import com.example.ui.MainViewModel
import com.example.ui.components.SectionHeader
import com.example.ui.theme.*

@Composable
fun ClassroomScreen(
    state: ClassroomState,
    viewModel: MainViewModel,
    onRequestSupport: () -> Unit
) {
    if (state.activeMode == "lecture") {
        BackHandler { viewModel.setClassroomMode("dashboard") }
        ClassroomLectureView(
            state = state,
            viewModel = viewModel,
            onRequestSupport = onRequestSupport
        )
        return
    }

    val courses = WebsiteAndCareerRepository.classroomCourses
    val filteredCourses = remember(state.searchQuery, state.sortOrder) {
        courses.filter { c ->
            state.searchQuery.isBlank() ||
                c.title.contains(state.searchQuery, true) ||
                c.badge.contains(state.searchQuery, true)
        }.let { list ->
            if (state.sortOrder == "newest") list.sortedByDescending { it.enrolledTimestamp }
            else list.sortedBy { it.enrolledTimestamp }
        }
    }

    val notifications = WebsiteAndCareerRepository.studioNotifications
    val visibleNotifs = if (state.notificationFilter == "unread") {
        notifications.filter { it.id !in state.readNotificationIds }
    } else {
        notifications
    }
    val unreadCount = notifications.count { it.id !in state.readNotificationIds }

    val heatmapDays = remember {
        (0 until 60).map { i ->
            when {
                i % 7 == 0 || i % 5 == 0 -> 3
                i % 3 == 0 -> 2
                i % 2 == 0 -> 1
                else -> 0
            }
        }
    }
    val displayedDays = if (state.heatmapRange == "30d") heatmapDays.drop(30) else heatmapDays
    val activeDaysCount = displayedDays.count { it > 0 }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("classroom_dashboard_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        // Studio Header
        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = ObsidianSurfaceElevated,
                border = BorderStroke(1.dp, SparkOrange.copy(alpha = 0.4f))
            ) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("EXPERT LEARNING STUDIO", style = MaterialTheme.typography.labelSmall, color = CampusMint)
                        TextButton(onClick = onRequestSupport) { Text("Doubt Desk Help", color = SparkOrange) }
                    }
                    Text("Code Studio LMS Portal", style = MaterialTheme.typography.headlineMedium, color = Color.White, fontWeight = FontWeight.ExtraBold)
                    Text("Track cohort progress, resume recorded HD masterclasses, run starter snippets & track your coding streak.", style = MaterialTheme.typography.bodySmall, color = TextSecondaryDark)
                }
            }
        }

        // Search & Sort Controls
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = viewModel::updateClassroomSearch,
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    placeholder = { Text("Search enrolled programs...") },
                    singleLine = true,
                    modifier = Modifier.weight(1f).testTag("classroom_search_input")
                )
                FilledTonalButton(
                    onClick = viewModel::toggleClassroomSort,
                    modifier = Modifier.defaultMinSize(minHeight = 52.dp).testTag("classroom_sort_button")
                ) {
                    Icon(Icons.Filled.SwapVert, contentDescription = "Sort cohorts", modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(if (state.sortOrder == "newest") "Newest" else "Oldest")
                }
            }
        }

        // Enrolled Courses List
        item {
            SectionHeader(badge = "MY COHORTS", title = "Enrolled Programs (${filteredCourses.size})")
        }
        items(filteredCourses, key = { it.id }) { course ->
            EnrolledCourseCard(
                course = course,
                onResumeLecture = { viewModel.setClassroomMode("lecture", course.id) }
            )
        }

        // Interactive 30d / 60d Coding Streak Heatmap
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text("CODING ACTIVITY STREAK", style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                            Text("$activeDaysCount active days in ${state.heatmapRange}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            listOf("30d", "60d").forEach { r ->
                                FilterChip(
                                    selected = state.heatmapRange == r,
                                    onClick = { viewModel.setHeatmapRange(r) },
                                    label = { Text(r) }
                                )
                            }
                        }
                    }

                    // 10 columns grid of interactive squares
                    val chunked = displayedDays.chunked(10)
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        chunked.forEachIndexed { rowIdx, rowLevels ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                rowLevels.forEachIndexed { colIdx, lvl ->
                                    val dayIndex = rowIdx * 10 + colIdx
                                    val boxColor = when (lvl) {
                                        3 -> CampusMint
                                        2 -> CampusMint.copy(alpha = 0.65f)
                                        1 -> CampusMint.copy(alpha = 0.30f)
                                        else -> MaterialTheme.colorScheme.surfaceVariant
                                    }
                                    val selected = state.selectedHeatmapDay == dayIndex
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(24.dp)
                                            .clip(RoundedCornerShape(6.dp))
                                            .background(boxColor)
                                            .then(if (selected) Modifier.border(2.dp, SparkOrange, RoundedCornerShape(6.dp)) else Modifier)
                                            .clickable { viewModel.selectHeatmapDay(dayIndex) }
                                    )
                                }
                            }
                        }
                    }
                    Text(
                        text = "Day #${state.selectedHeatmapDay + 1}: ${displayedDays.getOrNull(state.selectedHeatmapDay)?.times(2) ?: 0} coding submissions & PR commits",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        // Studio Notifications Center
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("STUDIO ALERTS ($unreadCount unread)", style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            FilterChip(selected = state.notificationFilter == "all", onClick = { viewModel.setNotificationFilter("all") }, label = { Text("All") })
                            FilterChip(selected = state.notificationFilter == "unread", onClick = { viewModel.setNotificationFilter("unread") }, label = { Text("Unread") })
                        }
                    }
                    visibleNotifs.forEach { n ->
                        val isRead = n.id in state.readNotificationIds
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = if (isRead) MaterialTheme.colorScheme.surfaceVariant else SparkOrange.copy(alpha = 0.12f),
                            modifier = Modifier.fillMaxWidth().clickable { viewModel.markNotificationRead(n.id) }
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                    Text(n.program, style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                                    Text(n.time, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                                Text(n.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text(n.detail, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }

        // Cohort Leaderboard
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("WEEKLY LEADERBOARD", style = MaterialTheme.typography.labelSmall, color = AcidLime)
                    WebsiteAndCareerRepository.leaderboardRanks.forEach { (rank, name, pts) ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalAlignment = Alignment.CenterVertically) {
                                Text("#$rank", style = MaterialTheme.typography.labelMedium, color = SparkOrange, fontWeight = FontWeight.Bold)
                                Text(name, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                            }
                            Text("$pts XP", style = MaterialTheme.typography.labelMedium, color = CampusMint)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EnrolledCourseCard(
    course: ClassroomCourse,
    onResumeLecture: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onResumeLecture)
            .testTag("classroom_course_${course.id}")
    ) {
        Column {
            Row(modifier = Modifier.padding(14.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Image(
                    painter = painterResource(id = course.imageRes),
                    contentDescription = course.title,
                    modifier = Modifier.size(84.dp).clip(RoundedCornerShape(14.dp)),
                    contentScale = ContentScale.Crop
                )
                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(course.badge, style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                        if (course.isLiveRecording) {
                            Surface(color = EmeraldLive.copy(alpha = 0.2f), shape = RoundedCornerShape(6.dp)) {
                                Text("LIVE HD", style = MaterialTheme.typography.labelSmall, color = EmeraldLive, modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp))
                            }
                        }
                    }
                    Text(course.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
                    Text("${course.enrolledDate} • Avg Score: ${course.score}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    LinearProgressIndicator(
                        progress = { course.progressPercent / 100f },
                        modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(4.dp)),
                        color = CampusMint
                    )
                    Text("${course.progressPercent}% Complete (${course.modulesCompleted}/${course.totalModules} modules)", style = MaterialTheme.typography.labelSmall)
                }
            }
            HorizontalDivider()
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("${course.subModulesCompleted}/${course.totalSubModules} Lessons", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Button(
                    onClick = onResumeLecture,
                    colors = ButtonDefaults.buttonColors(containerColor = SparkCrimson),
                    modifier = Modifier.defaultMinSize(minHeight = 40.dp).testTag("resume_lecture_${course.id}")
                ) {
                    Icon(Icons.Filled.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp), tint = Color.White)
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Enter Lecture Studio", color = Color.White, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
private fun ClassroomLectureView(
    state: ClassroomState,
    viewModel: MainViewModel,
    onRequestSupport: () -> Unit
) {
    val activeCourse = WebsiteAndCareerRepository.classroomCourses.firstOrNull { it.id == state.selectedCourseId }
        ?: WebsiteAndCareerRepository.classroomCourses.first()
    val flatLessons = activeCourse.modules.flatMap { mod -> mod.lessons.map { mod.key to it } }
    val currentIdx = flatLessons.indexOfFirst { it.second.title == state.activeLectureTitle }.coerceAtLeast(0)
    var chatInput by remember { mutableStateOf("") }
    val clipboard = LocalClipboardManager.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("classroom_lecture_view"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = { viewModel.setClassroomMode("dashboard") }, modifier = Modifier.testTag("lecture_back_button")) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back to Dashboard")
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("Studio Dashboard")
                }
                TextButton(onClick = onRequestSupport) {
                    Text("Ask Mentor", color = SparkOrange)
                }
            }
        }

        // Video Player Simulation Card
        item {
            Surface(
                shape = RoundedCornerShape(20.dp),
                color = ObsidianSurfaceElevated,
                border = BorderStroke(1.dp, ObsidianCardBorder)
            ) {
                Column {
                    Box(modifier = Modifier.height(195.dp).fillMaxWidth()) {
                        Image(
                            painter = painterResource(id = activeCourse.imageRes),
                            contentDescription = state.activeLectureTitle,
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                        Surface(
                            color = ObsidianBg.copy(alpha = 0.72f),
                            modifier = Modifier.fillMaxSize()
                        ) {}
                        Column(
                            modifier = Modifier.align(Alignment.Center).padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            IconButton(
                                onClick = viewModel::togglePlayback,
                                colors = IconButtonDefaults.iconButtonColors(containerColor = SparkCrimson, contentColor = Color.White),
                                modifier = Modifier.size(56.dp).testTag("lecture_play_toggle")
                            ) {
                                Icon(if (state.isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow, contentDescription = "Toggle Playback", modifier = Modifier.size(30.dp))
                            }
                            Text(state.activeLectureTitle, style = MaterialTheme.typography.titleMedium, color = Color.White, fontWeight = FontWeight.Bold)
                            Text(
                                text = if (state.isPlaying) "PLAYING AT ${state.playbackSpeed}x • HD STREAM" else "PAUSED • ${state.playbackSpeed}x",
                                style = MaterialTheme.typography.labelSmall,
                                color = CampusMint
                            )
                        }
                    }

                    // Playback Speed & Prev/Next controls
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.weight(1f)) {
                            items(listOf(0.75f, 1f, 1.25f, 1.5f, 2f)) { spd ->
                                FilterChip(
                                    selected = state.playbackSpeed == spd,
                                    onClick = { viewModel.setPlaybackSpeed(spd) },
                                    label = { Text("${spd}x") }
                                )
                            }
                        }
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                            IconButton(
                                enabled = currentIdx > 0,
                                onClick = {
                                    val prev = flatLessons[currentIdx - 1]
                                    viewModel.selectLecture(prev.first, prev.second.title)
                                }
                            ) { Icon(Icons.Filled.SkipPrevious, contentDescription = "Previous Lesson", tint = Color.White) }
                            IconButton(
                                enabled = currentIdx < flatLessons.lastIndex,
                                onClick = {
                                    val next = flatLessons[currentIdx + 1]
                                    viewModel.selectLecture(next.first, next.second.title)
                                }
                            ) { Icon(Icons.Filled.SkipNext, contentDescription = "Next Lesson", tint = Color.White) }
                        }
                    }
                }
            }
        }

        // Studio Workspace Tabs: Live Chat | Notes | Code & Kit
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("chat" to "Live Doubt Chat", "notes" to "Notes", "resources" to "Code & Kit").forEach { (key, label) ->
                    FilterChip(
                        selected = state.activeTabUnderVideo == key,
                        onClick = { viewModel.setLectureTab(key) },
                        label = { Text(label) },
                        modifier = Modifier.testTag("lecture_tab_$key")
                    )
                }
            }
        }

        when (state.activeTabUnderVideo) {
            "chat" -> {
                item {
                    Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surface, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            state.chatMessages.forEach { msg ->
                                Surface(shape = RoundedCornerShape(12.dp), color = if (msg.isMentor) SparkOrange.copy(alpha = 0.14f) else MaterialTheme.colorScheme.surfaceVariant) {
                                    Column(modifier = Modifier.fillMaxWidth().padding(10.dp)) {
                                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                            Text(msg.user, style = MaterialTheme.typography.labelSmall, color = if (msg.isMentor) SparkOrange else MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                                            Text(msg.time, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                        Text(msg.text, style = MaterialTheme.typography.bodySmall)
                                    }
                                }
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                                OutlinedTextField(
                                    value = chatInput,
                                    onValueChange = { chatInput = it },
                                    placeholder = { Text("Ask a doubt in live studio...") },
                                    singleLine = true,
                                    modifier = Modifier.weight(1f).testTag("lecture_chat_input")
                                )
                                FilledIconButton(
                                    onClick = { viewModel.sendDoubtChat(chatInput); chatInput = "" },
                                    modifier = Modifier.size(48.dp).testTag("lecture_chat_send")
                                ) {
                                    Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send doubt message")
                                }
                            }
                        }
                    }
                }
            }
            "notes" -> {
                item {
                    OutlinedTextField(
                        value = state.personalNotes,
                        onValueChange = viewModel::updateNotes,
                        label = { Text("Lecture Notes (${activeCourse.badge})") },
                        minLines = 5,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            "resources" -> {
                item {
                    Surface(shape = RoundedCornerShape(16.dp), color = MaterialTheme.colorScheme.surface, border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)) {
                        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                                Text(activeCourse.codeTitle, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, modifier = Modifier.weight(1f))
                                TextButton(onClick = {
                                    clipboard.setText(AnnotatedString(activeCourse.codeSnippet))
                                    viewModel.triggerResourceFeedback("Copied code snippet to clipboard!")
                                }) { Text("Copy Code") }
                            }
                            Surface(color = ObsidianBg, shape = RoundedCornerShape(12.dp)) {
                                Text(
                                    text = activeCourse.codeSnippet,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = CampusMint,
                                    modifier = Modifier.fillMaxWidth().padding(12.dp)
                                )
                            }
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                OutlinedButton(onClick = { viewModel.triggerResourceFeedback("Queued download: ${activeCourse.starterFile}") }, modifier = Modifier.weight(1f)) {
                                    Text("Starter ZIP", maxLines = 1)
                                }
                                OutlinedButton(onClick = { viewModel.triggerResourceFeedback("Queued download: ${activeCourse.slidesFile}") }, modifier = Modifier.weight(1f)) {
                                    Text("Slides PDF", maxLines = 1)
                                }
                            }
                            state.resourceBanner?.let { msg ->
                                Text(msg, style = MaterialTheme.typography.labelSmall, color = CampusMint)
                            }
                        }
                    }
                }
            }
        }

        // Curriculum Checklist
        item {
            SectionHeader(badge = "COURSE MODULES", title = "Lessons & Completion Checklist")
        }
        items(activeCourse.modules, key = { it.key }) { mod ->
            val open = state.openModuleKey == mod.key
            Surface(
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                modifier = Modifier.fillMaxWidth().clickable { viewModel.toggleModuleAccordion(mod.key) }
            ) {
                Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(mod.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        Icon(if (open) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore, contentDescription = null)
                    }
                    if (open) {
                        mod.lessons.forEach { lesson ->
                            val isSelected = lesson.title == state.activeLectureTitle
                            val isChecked = lesson.title in state.completedLessons
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (isSelected) SparkOrange.copy(alpha = 0.14f) else Color.Transparent)
                                    .clickable { viewModel.selectLecture(mod.key, lesson.title) }
                                    .padding(8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                    Checkbox(
                                        checked = isChecked,
                                        onCheckedChange = { viewModel.toggleLessonComplete(lesson.title) }
                                    )
                                    Text(lesson.title, style = MaterialTheme.typography.bodySmall, fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal)
                                }
                                Text(lesson.duration, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                    }
                }
            }
        }
    }
}
