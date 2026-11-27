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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.FeaturedProject
import com.example.data.FeaturedProjectsRepository
import com.example.ui.MainViewModel
import com.example.ui.ProjectsState
import com.example.ui.components.HeroGradientBanner
import com.example.ui.theme.*

@Composable
fun FeaturedProjectsScreen(
    state: ProjectsState,
    viewModel: MainViewModel,
    onOpenUrl: (String) -> Unit
) {
    val allProjects = remember { FeaturedProjectsRepository.projects }
    val filtered = remember(state.selectedCategory, state.searchQuery, allProjects) {
        allProjects.filter { p ->
            val catOk = state.selectedCategory == "All Projects" || p.category == state.selectedCategory
            val qOk = state.searchQuery.isBlank() ||
                p.title.contains(state.searchQuery, true) ||
                p.summary.contains(state.searchQuery, true) ||
                p.techStack.any { it.contains(state.searchQuery, true) }
            catOk && qOk
        }
    }
    val visible = filtered.take(state.visibleCount)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .testTag("featured_projects_screen"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            HeroGradientBanner(
                badge = "PRODUCTION PORTFOLIO & LIVE API SANDBOX",
                title = "55+ Real Student & Client Deployments",
                subtitle = "Inspect system architecture, launch 25 live web applications in your browser, and execute interactive REST API sandbox routes.",
                accent = CyanAccent
            )
        }

        // Search & Layout Switcher
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                OutlinedTextField(
                    value = state.searchQuery,
                    onValueChange = viewModel::updateProjectSearch,
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null) },
                    placeholder = { Text("Search React, RAG, FinTech, Docker...") },
                    singleLine = true,
                    modifier = Modifier.weight(1f).testTag("projects_search_input")
                )
                FilledTonalIconButton(
                    onClick = viewModel::toggleProjectLayout,
                    modifier = Modifier.size(52.dp).testTag("projects_layout_toggle")
                ) {
                    Icon(
                        imageVector = if (state.isGridView) Icons.Filled.ViewList else Icons.Filled.GridView,
                        contentDescription = "Toggle Project View Mode"
                    )
                }
            }
        }

        // 9 Categories + All
        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(FeaturedProjectsRepository.categories) { cat ->
                    FilterChip(
                        selected = state.selectedCategory == cat,
                        onClick = { viewModel.selectProjectCategory(cat) },
                        label = { Text(cat) },
                        modifier = Modifier.testTag("project_cat_$cat")
                    )
                }
            }
        }

        items(visible, key = { it.id }) { proj ->
            FeaturedProjectCard(
                project = proj,
                compact = !state.isGridView,
                onInspectSandbox = { viewModel.openProjectSandbox(proj) },
                onOpenLive = { onOpenUrl(proj.liveDomain) }
            )
        }

        if (visible.size < filtered.size) {
            item {
                OutlinedButton(
                    onClick = viewModel::loadMoreProjects,
                    modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp).testTag("projects_load_more")
                ) {
                    Text("Load More (${filtered.size - visible.size} remaining)")
                }
            }
        }
    }

    // Live Sandbox & Architecture Inspector Dialog
    state.activeSandboxProject?.let { proj ->
        AlertDialog(
            onDismissRequest = viewModel::closeProjectSandbox,
            title = {
                Column {
                    Text(proj.category.uppercase(), style = MaterialTheme.typography.labelSmall, color = CyanAccent)
                    Text(proj.title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                }
            },
            text = {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.heightIn(max = 420.dp)
                ) {
                    item {
                        Text("Lead: ${proj.leadEngineer} (${proj.cohort}) • Latency ${proj.responseLatency} • Uptime ${proj.uptime}",
                            style = MaterialTheme.typography.labelSmall, color = CampusMint)
                    }
                    item {
                        Text("Interactive Feature Toggles", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        proj.features.forEachIndexed { idx, feat ->
                            val enabled = idx !in state.disabledFeatureIndices
                            Row(
                                modifier = Modifier.fillMaxWidth().clickable { viewModel.toggleSandboxFeature(idx) }.padding(vertical = 3.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(feat, style = MaterialTheme.typography.bodySmall, modifier = Modifier.weight(1f))
                                Switch(checked = enabled, onCheckedChange = { viewModel.toggleSandboxFeature(idx) })
                            }
                        }
                    }
                    item {
                        Text("Live REST Sandbox Endpoints", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp), modifier = Modifier.padding(top = 4.dp)) {
                            items(proj.apiRoutes.size) { rIdx ->
                                FilterChip(
                                    selected = state.selectedRouteIndex == rIdx,
                                    onClick = { viewModel.runSandboxRoute(rIdx) },
                                    label = { Text(proj.apiRoutes[rIdx], style = MaterialTheme.typography.labelSmall) }
                                )
                            }
                        }
                    }
                    item {
                        Surface(color = ObsidianBg, shape = RoundedCornerShape(12.dp)) {
                            Text(
                                text = state.sandboxResponseJson,
                                style = MaterialTheme.typography.bodySmall,
                                color = CampusMint,
                                modifier = Modifier.fillMaxWidth().padding(10.dp)
                            )
                        }
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = { onOpenUrl(proj.liveDomain) },
                    colors = ButtonDefaults.buttonColors(containerColor = CyanAccent, contentColor = ObsidianBg)
                ) {
                    Text(if (proj.isExternalLive) "Open Live URL" else "Preview Domain", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = viewModel::closeProjectSandbox) { Text("Close") }
            }
        )
    }
}

@Composable
private fun FeaturedProjectCard(
    project: FeaturedProject,
    compact: Boolean,
    onInspectSandbox: () -> Unit,
    onOpenLive: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onInspectSandbox)
            .testTag("project_card_${project.id}")
    ) {
        Column {
            if (!compact) {
                Box(modifier = Modifier.height(140.dp).fillMaxWidth()) {
                    Image(
                        painter = painterResource(id = project.thumbnailRes),
                        contentDescription = project.title,
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                    Surface(
                        color = ObsidianBg.copy(alpha = 0.84f),
                        shape = RoundedCornerShape(999.dp),
                        modifier = Modifier.align(Alignment.TopStart).padding(10.dp)
                    ) {
                        Text(project.category, style = MaterialTheme.typography.labelSmall, color = CyanAccent, modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp))
                    }
                    if (project.isExternalLive) {
                        Surface(
                            color = EmeraldLive,
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.align(Alignment.TopEnd).padding(10.dp)
                        ) {
                            Text("LIVE URL", style = MaterialTheme.typography.labelSmall, color = ObsidianBg, fontWeight = FontWeight.Bold, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                        }
                    }
                }
            }
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("#${project.index} • ${project.cohort} • ${project.leadEngineer}", style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                Text(project.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Text(project.summary, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 2, overflow = TextOverflow.Ellipsis)
                LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    items(project.techStack) { tech ->
                        Surface(color = MaterialTheme.colorScheme.surfaceVariant, shape = RoundedCornerShape(6.dp)) {
                            Text(tech, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp))
                        }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = onInspectSandbox, modifier = Modifier.weight(1f).defaultMinSize(minHeight = 44.dp)) {
                        Icon(Icons.Filled.Terminal, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("API Sandbox")
                    }
                    if (project.isExternalLive) {
                        Button(
                            onClick = onOpenLive,
                            colors = ButtonDefaults.buttonColors(containerColor = CyanAccent, contentColor = ObsidianBg),
                            modifier = Modifier.weight(1f).defaultMinSize(minHeight = 44.dp)
                        ) {
                            Text("Launch Live", fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
