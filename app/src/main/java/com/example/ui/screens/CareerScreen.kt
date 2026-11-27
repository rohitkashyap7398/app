package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CareerRole
import com.example.data.WebsiteAndCareerRepository
import com.example.ui.CareerState
import com.example.ui.MainViewModel
import com.example.ui.components.HeroGradientBanner
import com.example.ui.components.SectionHeader
import com.example.ui.theme.*

@Composable
fun CareerScreen(
    state: CareerState,
    viewModel: MainViewModel,
    onRequestCallback: () -> Unit,
    onExploreCourses: () -> Unit
) {
    val allRoles = remember { WebsiteAndCareerRepository.careerRoles }
    val filteredRoles = remember(state.selectedCategory, state.selectedTrack, state.selectedLocation, state.searchQuery, allRoles) {
        allRoles.filter { r ->
            val catOk = state.selectedCategory == "all" || r.category == state.selectedCategory
            val trOk = state.selectedTrack == "all" || r.track == state.selectedTrack
            val locOk = state.selectedLocation == "All" || r.location == state.selectedLocation
            val qOk = state.searchQuery.isBlank() ||
                r.title.contains(state.searchQuery, true) ||
                r.department.contains(state.searchQuery, true) ||
                r.skills.any { it.contains(state.searchQuery, true) }
            catOk && trOk && locOk && qOk
        }
    }
    val orbitalRole = allRoles.firstOrNull { it.id == state.orbitalRoleId } ?: allRoles.first()

    val workflowStages = listOf(
        Triple("01 • Screen & Portfolio", "Application & Skill Fit", "Submit GitHub/Resume or sales portfolio—our hiring leads respond within 48 hours."),
        Triple("02 • Live Tech / Pitch Round", "Practical Evaluation", "Live full-stack build, DSA review, or consultative admissions mock conversation."),
        Triple("03 • Founder Offer", "Direct Team Onboarding", "Meet Mr. Rohit Kashyap at our Lucknow Tech Hub or hybrid remote onboarding.")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("career_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            HeroGradientBanner(
                badge = "JOIN THECODESPARK TEAM & PLACEMENT CELL",
                title = "Build India's Practical Coding School With Us",
                subtitle = "10 active openings across Full Stack Engineering, GenAI Mentorship, Admissions Counselling, Business Development, and Tech Internships.",
                accent = SparkOrange
            ) {
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    Button(
                        onClick = onRequestCallback,
                        colors = ButtonDefaults.buttonColors(containerColor = SparkCrimson),
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                    ) {
                        Text("Talk to HR", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                    OutlinedButton(
                        onClick = onExploreCourses,
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.35f)),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color.White),
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp)
                    ) {
                        Text("Student Programs")
                    }
                }
            }
        }

        // Orbital Role Spotlight Switcher
        item {
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, SparkOrange.copy(alpha = 0.45f))
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text("PRIORITY HIRING TRACKS", style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(allRoles.take(5), key = { it.id }) { role ->
                            FilterChip(
                                selected = orbitalRole.id == role.id,
                                onClick = { viewModel.selectOrbitalRole(role.id) },
                                label = { Text(role.title.substringBefore(" (")) }
                            )
                        }
                    }
                    Text(orbitalRole.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                    Text("${orbitalRole.location} • ${orbitalRole.type} • ${orbitalRole.compensation}", style = MaterialTheme.typography.labelMedium, color = CampusMint)
                    Text(orbitalRole.summary, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Button(
                        onClick = { viewModel.openCareerApply(orbitalRole) },
                        colors = ButtonDefaults.buttonColors(containerColor = SparkCrimson),
                        modifier = Modifier.defaultMinSize(minHeight = 44.dp)
                    ) {
                        Text("Quick Apply to Highlighted Role", color = Color.White)
                    }
                }
            }
        }

        // 3-Stage Hiring Workflow
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(badge = "FAST HIRING LOOP", title = "3-Stage Interview Pipeline")
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(workflowStages.size) { idx ->
                        FilterChip(
                            selected = state.workflowStage == idx,
                            onClick = { viewModel.selectCareerWorkflowStage(idx) },
                            label = { Text(workflowStages[idx].first) }
                        )
                    }
                }
                val stage = workflowStages[state.workflowStage]
                Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
                    Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(stage.second, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text(stage.third, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }

        // Search & Role Filters
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                SectionHeader(badge = "ALL OPENINGS (${filteredRoles.size})", title = "Explore Open Positions")
                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = { viewModel.setCareerFilters(search = it) },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    placeholder = { Text("Search React, BDE, Counsellor, GenAI...") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("career_search_input")
                )
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(listOf("All", "Lucknow Campus", "Hybrid", "Remote")) { loc ->
                        FilterChip(
                            selected = state.selectedLocation == loc,
                            onClick = { viewModel.setCareerFilters(location = loc) },
                            label = { Text(loc) }
                        )
                    }
                }
            }
        }

        items(filteredRoles, key = { it.id }) { role ->
            CareerRoleCard(role = role, onApply = { viewModel.openCareerApply(role) })
        }
    }

    // Quick Apply Dialog
    state.applyModalRole?.let { role ->
        AlertDialog(
            onDismissRequest = viewModel::closeCareerApply,
            title = {
                Column {
                    Text(role.department.uppercase(), style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                    Text("Apply: ${role.title}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                }
            },
            text = {
                if (state.applySuccess) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = CampusMint, modifier = Modifier.size(34.dp))
                        Text("Application submitted! Our hiring team will contact you within 48 hours.", style = MaterialTheme.typography.bodyMedium)
                    }
                } else {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = state.applicantName,
                            onValueChange = { viewModel.updateCareerApplyFields(name = it) },
                            label = { Text("Full Name *") },
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = state.applicantEmail,
                            onValueChange = { viewModel.updateCareerApplyFields(email = it) },
                            label = { Text("Email Address *") },
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = state.applicantPhone,
                            onValueChange = { viewModel.updateCareerApplyFields(phone = it) },
                            label = { Text("10-Digit Mobile *") },
                            singleLine = true
                        )
                        OutlinedTextField(
                            value = state.portfolioUrl,
                            onValueChange = { viewModel.updateCareerApplyFields(portfolio = it) },
                            label = { Text("Resume / GitHub / LinkedIn URL") },
                            singleLine = true
                        )
                        state.applyError?.let { err ->
                            Text(err, color = SparkRed, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            },
            confirmButton = {
                if (state.applySuccess) {
                    Button(onClick = viewModel::closeCareerApply) { Text("Done") }
                } else {
                    Button(
                        onClick = viewModel::submitCareerApplication,
                        enabled = !state.isApplying,
                        colors = ButtonDefaults.buttonColors(containerColor = SparkCrimson)
                    ) {
                        Text(if (state.isApplying) "Sending..." else "Submit Application", color = Color.White)
                    }
                }
            },
            dismissButton = {
                if (!state.applySuccess) {
                    TextButton(onClick = viewModel::closeCareerApply) { Text("Cancel") }
                }
            }
        )
    }
}

@Composable
private fun CareerRoleCard(role: CareerRole, onApply: () -> Unit) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth().testTag("career_role_${role.id}")
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(role.department.uppercase(), style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                Surface(color = CampusMint.copy(alpha = 0.16f), shape = RoundedCornerShape(8.dp)) {
                    Text(role.type, style = MaterialTheme.typography.labelSmall, color = CampusMint, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                }
            }
            Text(role.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text("${role.location} • ${role.experience} • ${role.compensation}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text(role.summary, style = MaterialTheme.typography.bodySmall)
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(role.skills) { sk ->
                    SuggestionChip(onClick = {}, label = { Text(sk, style = MaterialTheme.typography.labelSmall) })
                }
            }
            Button(
                onClick = onApply,
                colors = ButtonDefaults.buttonColors(containerColor = SparkCrimson),
                modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 46.dp)
            ) {
                Text("Apply for Position", color = Color.White, fontWeight = FontWeight.Bold)
            }
        }
    }
}
