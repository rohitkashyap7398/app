package com.example

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.CoursesRepository
import com.example.network.FormSubmitClient
import com.example.ui.MainViewModel
import com.example.ui.components.BrandTopBar
import com.example.ui.navigation.Routes
import com.example.ui.screens.*
import com.example.ui.theme.*
import kotlinx.coroutines.launch

private data class NavDestinationItem(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val testTag: String
)

class MainActivity : ComponentActivity() {

    private fun openUrl(url: String) {
        runCatching {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        }
    }

    private fun dialPhone(phone: String) {
        runCatching {
            startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone")))
        }
    }

    private fun openMailFallback(subject: String, body: String) {
        runCatching {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:${FormSubmitClient.SUPPORT_EMAIL}")
                putExtra(Intent.EXTRA_SUBJECT, subject)
                putExtra(Intent.EXTRA_TEXT, body)
            }
            startActivity(intent)
        }
    }

    @OptIn(ExperimentalMaterial3WindowSizeClassApi::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)

        setContent {
            val vm: MainViewModel = viewModel()
            val isDarkTheme by vm.isDarkTheme.collectAsStateWithLifecycle()
            val callbackState by vm.callbackState.collectAsStateWithLifecycle()
            val enrollState by vm.enrollState.collectAsStateWithLifecycle()
            val syllabusState by vm.syllabusState.collectAsStateWithLifecycle()
            val classroomState by vm.classroomState.collectAsStateWithLifecycle()
            val projectsState by vm.projectsState.collectAsStateWithLifecycle()
            val careerState by vm.careerState.collectAsStateWithLifecycle()

            val windowSizeClass = calculateWindowSizeClass(this)
            val useNavRail = windowSizeClass.widthSizeClass != WindowWidthSizeClass.Compact

            TheCodeSparkTheme(darkTheme = isDarkTheme) {
                val navController = rememberNavController()
                val backStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = backStackEntry?.destination?.route ?: Routes.ROUTE_HOME
                val drawerState = rememberDrawerState(DrawerValue.Closed)
                val scope = rememberCoroutineScope()

                val primaryNavItems = remember {
                    listOf(
                        NavDestinationItem(Routes.ROUTE_HOME, "Home", Icons.Filled.Home, "nav_home"),
                        NavDestinationItem(Routes.ROUTE_COURSES, "Cohorts", Icons.Filled.School, "nav_courses"),
                        NavDestinationItem(Routes.ROUTE_CLASSROOM, "Studio", Icons.Filled.LaptopMac, "nav_studio"),
                        NavDestinationItem(Routes.ROUTE_PROJECTS, "Projects", Icons.Filled.Code, "nav_projects"),
                        NavDestinationItem(Routes.ROUTE_OFFLINE, "Campus", Icons.Filled.LocationCity, "nav_campus")
                    )
                }

                fun navigateTopLevel(route: String) {
                    navController.navigate(route) {
                        popUpTo(Routes.ROUTE_HOME) { saveState = true }
                        launchSingleTop = true
                        restoreState = true
                    }
                }

                ModalNavigationDrawer(
                    drawerState = drawerState,
                    drawerContent = {
                        ModalDrawerSheet(
                            modifier = Modifier.width(300.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text("THECODESPARK HUB", style = MaterialTheme.typography.labelSmall, color = SparkOrange)
                                Text("Programs & Portals", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold)
                            }
                            HorizontalDivider()
                            Spacer(modifier = Modifier.height(6.dp))

                            val drawerRoutes = listOf(
                                Triple(Routes.ROUTE_HOME, "Home Overview", Icons.Filled.Home),
                                Triple(Routes.ROUTE_COURSES, "All 12 Courses & Cohorts", Icons.Filled.School),
                                Triple(Routes.courseDetail("summer-training"), "45-Day Summer Training", Icons.Filled.WbSunny),
                                Triple(Routes.ROUTE_BOOTCAMP, "100-Day Intensive Bootcamp", Icons.Filled.RocketLaunch),
                                Triple(Routes.ROUTE_CLASSROOM, "Code Studio LMS", Icons.Filled.LaptopMac),
                                Triple(Routes.ROUTE_OFFLINE, "Lucknow Tech Campus", Icons.Filled.LocationCity),
                                Triple(Routes.ROUTE_PROJECTS, "Featured Projects & API Sandbox", Icons.Filled.Terminal),
                                Triple(Routes.ROUTE_CAREER, "Careers & Hiring Hub", Icons.Filled.Work)
                            )

                            drawerRoutes.forEach { (route, label, icon) ->
                                val selected = currentRoute == route || (route.startsWith(Routes.ROUTE_COURSE_DETAIL) && currentRoute.startsWith(Routes.ROUTE_COURSE_DETAIL))
                                NavigationDrawerItem(
                                    icon = { Icon(icon, contentDescription = null) },
                                    label = { Text(label) },
                                    selected = selected,
                                    onClick = {
                                        scope.launch { drawerState.close() }
                                        navController.navigate(route) { launchSingleTop = true }
                                    },
                                    modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                                )
                            }

                            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                            NavigationDrawerItem(
                                icon = { Icon(Icons.Filled.PictureAsPdf, contentDescription = null, tint = SparkOrange) },
                                label = { Text("Syllabus Explorer & PDF") },
                                selected = false,
                                onClick = {
                                    scope.launch { drawerState.close() }
                                    vm.openSyllabus("ignite-1")
                                },
                                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                            )
                            NavigationDrawerItem(
                                icon = { Icon(Icons.Filled.Call, contentDescription = null, tint = CampusMint) },
                                label = { Text("Call +91 7398839769") },
                                selected = false,
                                onClick = {
                                    scope.launch { drawerState.close() }
                                    dialPhone("+917398839769")
                                },
                                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                            )
                        }
                    }
                ) {
                    Scaffold(
                        topBar = {
                            BrandTopBar(
                                isDarkTheme = isDarkTheme,
                                onToggleTheme = vm::toggleTheme,
                                onLogoClick = { navigateTopLevel(Routes.ROUTE_HOME) },
                                onOpenMenu = { scope.launch { drawerState.open() } },
                                onRequestCallback = { vm.openCallback() }
                            )
                        },
                        bottomBar = {
                            if (!useNavRail) {
                                NavigationBar(
                                    containerColor = MaterialTheme.colorScheme.surface,
                                    tonalElevation = 6.dp
                                ) {
                                    primaryNavItems.forEach { item ->
                                        val isSelected = currentRoute == item.route ||
                                            (item.route == Routes.ROUTE_COURSES && currentRoute.startsWith(Routes.ROUTE_COURSE_DETAIL))
                                        NavigationBarItem(
                                            selected = isSelected,
                                            onClick = { navigateTopLevel(item.route) },
                                            icon = { Icon(item.icon, contentDescription = item.label) },
                                            label = { Text(item.label, maxLines = 1) },
                                            modifier = Modifier.testTag(item.testTag)
                                        )
                                    }
                                }
                            }
                        }
                    ) { innerPadding ->
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                        ) {
                            if (useNavRail) {
                                NavigationRail(
                                    containerColor = MaterialTheme.colorScheme.surface
                                ) {
                                    primaryNavItems.forEach { item ->
                                        val isSelected = currentRoute == item.route ||
                                            (item.route == Routes.ROUTE_COURSES && currentRoute.startsWith(Routes.ROUTE_COURSE_DETAIL))
                                        NavigationRailItem(
                                            selected = isSelected,
                                            onClick = { navigateTopLevel(item.route) },
                                            icon = { Icon(item.icon, contentDescription = item.label) },
                                            label = { Text(item.label) }
                                        )
                                    }
                                    NavigationRailItem(
                                        selected = currentRoute == Routes.ROUTE_BOOTCAMP,
                                        onClick = { navigateTopLevel(Routes.ROUTE_BOOTCAMP) },
                                        icon = { Icon(Icons.Filled.RocketLaunch, contentDescription = "Bootcamp") },
                                        label = { Text("Bootcamp") }
                                    )
                                    NavigationRailItem(
                                        selected = currentRoute == Routes.ROUTE_CAREER,
                                        onClick = { navigateTopLevel(Routes.ROUTE_CAREER) },
                                        icon = { Icon(Icons.Filled.Work, contentDescription = "Career") },
                                        label = { Text("Career") }
                                    )
                                }
                            }

                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .widthIn(max = 960.dp)
                                    .align(Alignment.CenterVertically)
                            ) {
                                NavHost(
                                    navController = navController,
                                    startDestination = Routes.ROUTE_HOME
                                ) {
                                    composable(Routes.ROUTE_HOME) {
                                        HomeScreen(
                                            onExploreCourses = { navigateTopLevel(Routes.ROUTE_COURSES) },
                                            onOpenCourseDetail = { cid -> navController.navigate(Routes.courseDetail(cid)) },
                                            onEnrollCourse = vm::openEnroll,
                                            onRequestCallback = vm::openCallback,
                                            onOpenSyllabus = vm::openSyllabus,
                                            onNavigateBootcamp = { navController.navigate(Routes.ROUTE_BOOTCAMP) },
                                            onNavigateOffline = { navigateTopLevel(Routes.ROUTE_OFFLINE) },
                                            onNavigateProjects = { navigateTopLevel(Routes.ROUTE_PROJECTS) },
                                            onNavigateCareer = { navController.navigate(Routes.ROUTE_CAREER) },
                                            onOpenUrl = ::openUrl,
                                            onDialPhone = ::dialPhone
                                        )
                                    }
                                    composable(Routes.ROUTE_COURSES) {
                                        CoursesCatalogScreen(
                                            onOpenCourseDetail = { cid -> navController.navigate(Routes.courseDetail(cid)) },
                                            onEnrollCourse = vm::openEnroll,
                                            onOpenSyllabus = vm::openSyllabus
                                        )
                                    }
                                    composable(
                                        route = "${Routes.ROUTE_COURSE_DETAIL}/{courseId}",
                                        arguments = listOf(navArgument("courseId") { type = NavType.StringType })
                                    ) { entry ->
                                        val cid = entry.arguments?.getString("courseId") ?: "ignite-1"
                                        CourseDetailScreen(
                                            courseId = cid,
                                            onBack = { navController.popBackStack() },
                                            onSwitchCourse = { nextId ->
                                                navController.navigate(Routes.courseDetail(nextId)) {
                                                    popUpTo("${Routes.ROUTE_COURSE_DETAIL}/{courseId}") { inclusive = true }
                                                }
                                            },
                                            onEnrollCourse = vm::openEnroll,
                                            onOpenSyllabus = vm::openSyllabus,
                                            onRequestCallback = vm::openCallback
                                        )
                                    }
                                    composable(Routes.ROUTE_BOOTCAMP) {
                                        BootcampScreen(
                                            onApplyNow = { vm.openEnroll(CoursesRepository.findById("ignite-1")) },
                                            onRequestCallback = { vm.openCallback("100-Day Intensive Bootcamp") },
                                            onViewSyllabus = { vm.openSyllabus("ignite-1") }
                                        )
                                    }
                                    composable(Routes.ROUTE_CLASSROOM) {
                                        ClassroomScreen(
                                            state = classroomState,
                                            viewModel = vm,
                                            onRequestSupport = { vm.openCallback("Code Studio Support") }
                                        )
                                    }
                                    composable(Routes.ROUTE_OFFLINE) {
                                        OfflineCampusScreen(
                                            onApplyOffline = { vm.openEnroll(CoursesRepository.findById("summer-training")) },
                                            onRequestCallback = { vm.openCallback("Lucknow On-Campus Admissions") },
                                            onDialCampus = ::dialPhone
                                        )
                                    }
                                    composable(Routes.ROUTE_PROJECTS) {
                                        FeaturedProjectsScreen(
                                            state = projectsState,
                                            viewModel = vm,
                                            onOpenUrl = ::openUrl
                                        )
                                    }
                                    composable(Routes.ROUTE_CAREER) {
                                        CareerScreen(
                                            state = careerState,
                                            viewModel = vm,
                                            onRequestCallback = { vm.openCallback("Careers & Hiring Cell") },
                                            onExploreCourses = { navigateTopLevel(Routes.ROUTE_COURSES) }
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                // Global Interactive Modal Bottom Sheets
                CallbackModalSheet(
                    state = callbackState,
                    onDismiss = vm::closeCallback,
                    onUpdate = vm::updateCallbackField,
                    onSubmit = vm::submitCallback,
                    onOpenEmailFallback = ::openMailFallback
                )
                EnrollModalSheet(
                    state = enrollState,
                    effectivePrice = vm.effectiveEnrollPrice(enrollState),
                    promoApplied = vm.isPromoApplied(enrollState.promoCode),
                    onDismiss = vm::closeEnroll,
                    onUpdate = vm::updateEnrollField,
                    onSubmit = vm::submitEnrollment
                )
                SyllabusModalSheet(
                    state = syllabusState,
                    onDismiss = vm::closeSyllabus,
                    onSelectTrack = vm::selectSyllabusTrack,
                    onUpdateSearch = vm::updateSyllabusSearch,
                    onToggleModule = vm::toggleSyllabusModule,
                    onExpandCollapseAll = vm::expandOrCollapseAllSyllabus
                )
            }
        }
    }
}
