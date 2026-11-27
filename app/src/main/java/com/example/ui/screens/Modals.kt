package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.CoursesRepository
import com.example.ui.CallbackFormState
import com.example.ui.EnrollFormState
import com.example.ui.SyllabusModalState
import com.example.ui.theme.*
import com.example.util.PdfSyllabusExporter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CallbackModalSheet(
    state: CallbackFormState,
    onDismiss: () -> Unit,
    onUpdate: (String?, String?, String?, String?, String?) -> Unit,
    onSubmit: () -> Unit,
    onOpenEmailFallback: (String, String) -> Unit
) {
    if (!state.isOpen) return
    val topics = listOf(
        "IGNITE 1.0 Full Stack + GenAI",
        "IGNITE 2.0 Developer Cohort",
        "IGNITE 3.0 Data Analytics",
        "45-Day Summer Industrial Training",
        "100-Day Intensive Bootcamp",
        "Lucknow On-Campus Admissions"
    )

    ModalBottomSheet(onDismissRequest = onDismiss) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
                .testTag("callback_modal_sheet"),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 28.dp)
        ) {
            item {
                Text("REQUEST ADMISSIONS CALLBACK", style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                Text("Talk 1-on-1 with our Career Desk", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
            }

            if (state.submittedSuccess) {
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = CampusMint.copy(alpha = 0.16f),
                        border = BorderStroke(1.dp, CampusMint)
                    ) {
                        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = CampusMint, modifier = Modifier.size(34.dp))
                            Text("Callback Request Received!", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text("Our counselor at TheCodeSpark Technologies Private Limited will call you within 2 hours.", style = MaterialTheme.typography.bodyMedium)
                            Button(onClick = onDismiss, modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp)) {
                                Text("Done")
                            }
                        }
                    }
                }
            } else {
                item {
                    OutlinedTextField(
                        value = state.name,
                        onValueChange = { onUpdate(it, null, null, null, null) },
                        label = { Text("Full Name *") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("callback_name_input")
                    )
                }
                item {
                    OutlinedTextField(
                        value = state.email,
                        onValueChange = { onUpdate(null, it, null, null, null) },
                        label = { Text("Email Address *") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("callback_email_input")
                    )
                }
                item {
                    OutlinedTextField(
                        value = state.phone,
                        onValueChange = { onUpdate(null, null, it, null, null) },
                        label = { Text("10-Digit Mobile / WhatsApp (+91) *") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("callback_phone_input")
                    )
                }
                item {
                    Text("Enquiry Topic", style = MaterialTheme.typography.labelLarge)
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
                        items(topics) { topic ->
                            FilterChip(
                                selected = state.enquiryFor == topic,
                                onClick = { onUpdate(null, null, null, topic, null) },
                                label = { Text(topic) }
                            )
                        }
                    }
                }
                item {
                    OutlinedTextField(
                        value = state.message,
                        onValueChange = { onUpdate(null, null, null, null, it) },
                        label = { Text("Questions or College Name (Optional)") },
                        minLines = 2,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                state.errorText?.let { err ->
                    item {
                        Text(err, color = SparkRed, style = MaterialTheme.typography.bodySmall)
                        if (state.fallbackMailtoSubject != null && state.fallbackMailtoBody != null) {
                            Spacer(modifier = Modifier.height(6.dp))
                            OutlinedButton(
                                onClick = { onOpenEmailFallback(state.fallbackMailtoSubject, state.fallbackMailtoBody) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text("Open Email App")
                            }
                        }
                    }
                }
                item {
                    Button(
                        onClick = onSubmit,
                        enabled = !state.isSubmitting,
                        colors = ButtonDefaults.buttonColors(containerColor = SparkCrimson),
                        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 50.dp).testTag("callback_submit_button")
                    ) {
                        if (state.isSubmitting) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White, strokeWidth = 2.dp)
                        } else {
                            Text("Request Free Callback", color = Color.White, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EnrollModalSheet(
    state: EnrollFormState,
    effectivePrice: Int,
    promoApplied: Boolean,
    onDismiss: () -> Unit,
    onUpdate: (String?, String?, String?, String?, String?) -> Unit,
    onSubmit: () -> Unit
) {
    val course = state.course
    if (!state.isOpen || course == null) return
    val batches = listOf("Regular Batch (Mon–Sat)", "Weekend Batch (Sat–Sun)")

    ModalBottomSheet(onDismissRequest = onDismiss) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp)
                .testTag("enroll_modal_sheet"),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 28.dp)
        ) {
            item {
                Text(if (course.isComingSoon) "PRIORITY SEAT PRE-BOOKING" else "DIRECT COHORT ENROLLMENT", style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                Text(course.codeName, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
                Text(course.title, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }

            if (state.submittedSuccess) {
                item {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = CampusMint.copy(alpha = 0.16f),
                        border = BorderStroke(1.dp, CampusMint)
                    ) {
                        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Filled.Verified, contentDescription = null, tint = CampusMint, modifier = Modifier.size(34.dp))
                            Text("Seat Registration Submitted!", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                            Text("Fee locked at ₹$effectivePrice for ${course.codeName}. Our counselor will share your portal credentials & batch onboarding link shortly.", style = MaterialTheme.typography.bodyMedium)
                            Button(onClick = onDismiss, modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp)) {
                                Text("Continue Exploring")
                            }
                        }
                    }
                }
            } else {
                item {
                    Surface(shape = RoundedCornerShape(14.dp), color = MaterialTheme.colorScheme.surfaceVariant) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text("Payable Cohort Fee", style = MaterialTheme.typography.labelSmall)
                                Text("₹$effectivePrice", style = MaterialTheme.typography.headlineMedium, color = SparkOrange, fontWeight = FontWeight.ExtraBold)
                            }
                            if (promoApplied) {
                                Surface(color = CampusMint.copy(alpha = 0.2f), shape = RoundedCornerShape(8.dp)) {
                                    Text("10% PROMO APPLIED", style = MaterialTheme.typography.labelSmall, color = CampusMint, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                                }
                            }
                        }
                    }
                }

                item {
                    OutlinedTextField(
                        value = state.name,
                        onValueChange = { onUpdate(it, null, null, null, null) },
                        label = { Text("Student Full Name *") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("enroll_name_input")
                    )
                }
                item {
                    OutlinedTextField(
                        value = state.email,
                        onValueChange = { onUpdate(null, it, null, null, null) },
                        label = { Text("Email Address *") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("enroll_email_input")
                    )
                }
                item {
                    OutlinedTextField(
                        value = state.phone,
                        onValueChange = { onUpdate(null, null, it, null, null) },
                        label = { Text("WhatsApp Number (+91) *") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("enroll_phone_input")
                    )
                }
                item {
                    Text("Batch Preference", style = MaterialTheme.typography.labelLarge)
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.padding(top = 6.dp)) {
                        batches.forEach { batch ->
                            FilterChip(
                                selected = state.batchType == batch,
                                onClick = { onUpdate(null, null, null, batch, null) },
                                label = { Text(if (batch.startsWith("Regular")) "Regular" else "Weekend") }
                            )
                        }
                    }
                }
                item {
                    OutlinedTextField(
                        value = state.promoCode,
                        onValueChange = { onUpdate(null, null, null, null, it) },
                        label = { Text("Promo Code (Try SPARK10 or SHER10)") },
                        singleLine = true,
                        trailingIcon = {
                            if (promoApplied) Icon(Icons.Filled.CheckCircle, contentDescription = "Promo valid", tint = CampusMint)
                        },
                        modifier = Modifier.fillMaxWidth().testTag("enroll_promo_input")
                    )
                }

                state.errorText?.let { err ->
                    item { Text(err, color = SparkRed, style = MaterialTheme.typography.bodySmall) }
                }

                item {
                    Button(
                        onClick = onSubmit,
                        enabled = !state.isSubmitting,
                        colors = ButtonDefaults.buttonColors(containerColor = SparkCrimson),
                        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 50.dp).testTag("enroll_submit_button")
                    ) {
                        if (state.isSubmitting) {
                            CircularProgressIndicator(modifier = Modifier.size(20.dp), color = Color.White, strokeWidth = 2.dp)
                        } else {
                            Text(
                                text = if (course.isComingSoon) "Pre-Book Seat at ₹$effectivePrice" else "Complete Enrollment • ₹$effectivePrice",
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SyllabusModalSheet(
    state: SyllabusModalState,
    onDismiss: () -> Unit,
    onSelectTrack: (String) -> Unit,
    onUpdateSearch: (String) -> Unit,
    onToggleModule: (Int) -> Unit,
    onExpandCollapseAll: (Boolean) -> Unit
) {
    if (!state.isOpen) return
    val context = LocalContext.current
    val course = CoursesRepository.findById(state.selectedCourseId)
    val trackChoices = listOf("ignite-1", "ignite-2", "ignite-3", "summer-training", "ai-agents")
    val filteredModules = course.modules.filter { mod ->
        state.searchQuery.isBlank() ||
            mod.title.contains(state.searchQuery, true) ||
            mod.desc.contains(state.searchQuery, true) ||
            mod.topics.any { it.contains(state.searchQuery, true) }
    }

    ModalBottomSheet(onDismissRequest = onDismiss) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 18.dp)
                .testTag("syllabus_modal_sheet"),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 28.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("OFFICIAL CURRICULUM EXPLORER", style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                        Text("${course.codeName} Syllabus", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.ExtraBold)
                    }
                    FilledTonalButton(
                        onClick = { PdfSyllabusExporter.exportAndShareSyllabus(context, course) },
                        modifier = Modifier.testTag("export_syllabus_pdf_button")
                    ) {
                        Icon(Icons.Filled.Download, contentDescription = "Download Syllabus PDF", modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("PDF")
                    }
                }
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(trackChoices) { id ->
                        val c = CoursesRepository.findById(id)
                        FilterChip(
                            selected = c.id == course.id,
                            onClick = { onSelectTrack(c.id) },
                            label = { Text(c.codeName) }
                        )
                    }
                }
            }

            item {
                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = onUpdateSearch,
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    placeholder = { Text("Search topics (React, RAG, SQL, Spring, Docker)...") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth().testTag("syllabus_search_input")
                )
            }

            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    TextButton(onClick = { onExpandCollapseAll(true) }) { Text("Expand All") }
                    TextButton(onClick = { onExpandCollapseAll(false) }) { Text("Collapse All") }
                }
            }

            items(filteredModules, key = { it.id }) { mod ->
                val expanded = mod.id in state.expandedModuleIds
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant,
                    modifier = Modifier.fillMaxWidth().clickable { onToggleModule(mod.id) }
                ) {
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(mod.name, style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                                Text(mod.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                            }
                            Icon(if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore, contentDescription = null)
                        }
                        if (expanded) {
                            mod.topics.forEach { topic ->
                                Text("• $topic", style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }
            }
        }
    }
}
