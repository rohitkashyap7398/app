package com.example.ui

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import com.example.network.FormSubmitClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CallbackFormState(
    val isOpen: Boolean = false,
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val enquiryFor: String = "IGNITE 1.0 Full Stack + GenAI",
    val message: String = "",
    val isSubmitting: Boolean = false,
    val errorText: String? = null,
    val submittedSuccess: Boolean = false,
    val fallbackMailtoSubject: String? = null,
    val fallbackMailtoBody: String? = null
)

data class EnrollFormState(
    val isOpen: Boolean = false,
    val course: Course? = null,
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val batchType: String = "Regular Batch (Mon–Sat)",
    val promoCode: String = "",
    val isSubmitting: Boolean = false,
    val errorText: String? = null,
    val submittedSuccess: Boolean = false
)

data class SyllabusModalState(
    val isOpen: Boolean = false,
    val selectedCourseId: String = "ignite-1",
    val searchQuery: String = "",
    val expandedModuleIds: Set<Int> = setOf(1, 0)
)

data class ClassroomState(
    val activeMode: String = "dashboard", // "dashboard" | "lecture"
    val selectedCourseId: String = "ignite-1",
    val isPlaying: Boolean = true,
    val playbackSpeed: Float = 1f,
    val activeTabUnderVideo: String = "chat", // "chat" | "notes" | "resources"
    val completedLessons: Set<String> = setOf(
        "Welcome & Onboarding to TheCodeSpark Technologies",
        "Setting up IDE, Terminal & Git Keys",
        "5-Track Architecture & Project Scoping",
        "Corporate GitFlow, Jira Sprints & Code Ownership"
    ),
    val searchQuery: String = "",
    val sortOrder: String = "oldest",
    val notificationFilter: String = "all",
    val readNotificationIds: Set<Int> = setOf(3),
    val heatmapRange: String = "60d",
    val selectedHeatmapDay: Int = 59,
    val chatMessages: List<ChatPost> = listOf(
        ChatPost(1, "Kushagra P.", "Sir, should we validate API payloads on the server action boundary as well?", "2m ago"),
        ChatPost(2, "Rohit Kashyap (Mentor)", "Yes—always validate inputs with Zod at the server boundary before touching PostgreSQL.", "1m ago", isMentor = true),
        ChatPost(3, "Shruti S.", "Tried the lab setup on local Vite + Node, running cleanly now.", "Just now")
    ),
    val personalNotes: String = "• Remember Zod validation on every backend controller\n• Check Redis TTL invalidation after mutations",
    val openModuleKey: String = "core",
    val activeLectureTitle: String = "React 19 Compiler, Server Actions & Type-Safe Forms",
    val resourceBanner: String? = null
)

data class ProjectsState(
    val selectedCategory: String = "All Projects",
    val searchQuery: String = "",
    val isGridView: Boolean = true,
    val visibleCount: Int = 12,
    val activeSandboxProject: FeaturedProject? = null,
    val selectedRouteIndex: Int = 0,
    val disabledFeatureIndices: Set<Int> = emptySet(),
    val sandboxResponseJson: String = ""
)

data class CareerState(
    val selectedCategory: String = "all",
    val selectedTrack: String = "all",
    val selectedLocation: String = "All",
    val searchQuery: String = "",
    val orbitalRoleId: String = "fullstack-developer",
    val workflowStage: Int = 0,
    val applyModalRole: CareerRole? = null,
    val applicantName: String = "",
    val applicantEmail: String = "",
    val applicantPhone: String = "",
    val portfolioUrl: String = "",
    val isApplying: Boolean = false,
    val applyError: String? = null,
    val applySuccess: Boolean = false
)

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val prefs = application.getSharedPreferences("thecodespark_prefs", Context.MODE_PRIVATE)

    private val _isDarkTheme = MutableStateFlow(prefs.getBoolean("dark_theme", true))
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    private val _callbackState = MutableStateFlow(CallbackFormState())
    val callbackState: StateFlow<CallbackFormState> = _callbackState.asStateFlow()

    private val _enrollState = MutableStateFlow(EnrollFormState())
    val enrollState: StateFlow<EnrollFormState> = _enrollState.asStateFlow()

    private val _syllabusState = MutableStateFlow(SyllabusModalState())
    val syllabusState: StateFlow<SyllabusModalState> = _syllabusState.asStateFlow()

    private val _classroomState = MutableStateFlow(ClassroomState())
    val classroomState: StateFlow<ClassroomState> = _classroomState.asStateFlow()

    private val _projectsState = MutableStateFlow(ProjectsState())
    val projectsState: StateFlow<ProjectsState> = _projectsState.asStateFlow()

    private val _careerState = MutableStateFlow(CareerState())
    val careerState: StateFlow<CareerState> = _careerState.asStateFlow()

    fun toggleTheme() {
        val next = !_isDarkTheme.value
        _isDarkTheme.value = next
        prefs.edit().putBoolean("dark_theme", next).apply()
    }

    // Callback Modal
    fun openCallback(topic: String? = null) {
        _callbackState.update {
            it.copy(
                isOpen = true,
                enquiryFor = topic ?: it.enquiryFor,
                errorText = null,
                submittedSuccess = false,
                fallbackMailtoSubject = null
            )
        }
    }

    fun closeCallback() {
        _callbackState.update { it.copy(isOpen = false, errorText = null, fallbackMailtoSubject = null) }
    }

    fun updateCallbackField(
        name: String? = null,
        email: String? = null,
        phone: String? = null,
        enquiryFor: String? = null,
        message: String? = null
    ) {
        _callbackState.update {
            it.copy(
                name = name ?: it.name,
                email = email ?: it.email,
                phone = phone ?: it.phone,
                enquiryFor = enquiryFor ?: it.enquiryFor,
                message = message ?: it.message,
                errorText = null
            )
        }
    }

    fun submitCallback() {
        val current = _callbackState.value
        val digitsPhone = current.phone.filter { it.isDigit() }.takeLast(10)
        if (current.name.trim().length < 2) {
            _callbackState.update { it.copy(errorText = "Please enter your full name.") }
            return
        }
        if (!current.email.contains("@") || !current.email.contains(".")) {
            _callbackState.update { it.copy(errorText = "Please enter a valid email address.") }
            return
        }
        if (digitsPhone.length != 10) {
            _callbackState.update { it.copy(errorText = "Please enter a valid 10-digit mobile number.") }
            return
        }

        _callbackState.update { it.copy(isSubmitting = true, errorText = null) }
        viewModelScope.launch {
            val subject = "Callback Request: ${current.enquiryFor} - ${current.name.trim()}"
            val result = FormSubmitClient.submitEnquiry(
                subject = subject,
                fields = mapOf(
                    "Full Name" to current.name.trim(),
                    "Email" to current.email.trim(),
                    "Phone" to "+91 $digitsPhone",
                    "Enquiry Topic" to current.enquiryFor,
                    "Message" to current.message.ifBlank { "Requested callback from Android app" }
                )
            )
            if (result.isSuccess) {
                _callbackState.update { it.copy(isSubmitting = false, submittedSuccess = true) }
            } else {
                val body = "Name: ${current.name}\nPhone: +91 $digitsPhone\nEmail: ${current.email}\nTopic: ${current.enquiryFor}\nMessage: ${current.message}"
                _callbackState.update {
                    it.copy(
                        isSubmitting = false,
                        errorText = "Could not reach admissions server. Tap 'Open Email App' to send directly.",
                        fallbackMailtoSubject = subject,
                        fallbackMailtoBody = body
                    )
                }
            }
        }
    }

    // Enroll Modal (preserves SPARK10 / SHER10 10% calculation)
    fun openEnroll(course: Course) {
        _enrollState.update {
            it.copy(
                isOpen = true,
                course = course,
                errorText = null,
                submittedSuccess = false
            )
        }
    }

    fun closeEnroll() {
        _enrollState.update { it.copy(isOpen = false, errorText = null) }
    }

    fun updateEnrollField(
        name: String? = null,
        email: String? = null,
        phone: String? = null,
        batchType: String? = null,
        promoCode: String? = null
    ) {
        _enrollState.update {
            it.copy(
                name = name ?: it.name,
                email = email ?: it.email,
                phone = phone ?: it.phone,
                batchType = batchType ?: it.batchType,
                promoCode = promoCode ?: it.promoCode,
                errorText = null
            )
        }
    }

    fun effectiveEnrollPrice(state: EnrollFormState): Int {
        val base = state.course?.price ?: return 0
        val normalized = state.promoCode.trim().uppercase()
        return if (normalized == "SPARK10" || normalized == "SHER10") {
            (base * 0.90).toInt()
        } else {
            base
        }
    }

    fun isPromoApplied(promo: String): Boolean {
        val n = promo.trim().uppercase()
        return n == "SPARK10" || n == "SHER10"
    }

    fun submitEnrollment() {
        val current = _enrollState.value
        val course = current.course ?: return
        val digitsPhone = current.phone.filter { it.isDigit() }.takeLast(10)
        if (current.name.trim().length < 2) {
            _enrollState.update { it.copy(errorText = "Please enter student full name.") }
            return
        }
        if (!current.email.contains("@") || !current.email.contains(".")) {
            _enrollState.update { it.copy(errorText = "Please enter a valid email address.") }
            return
        }
        if (digitsPhone.length != 10) {
            _enrollState.update { it.copy(errorText = "Please enter a valid 10-digit WhatsApp number.") }
            return
        }
        _enrollState.update { it.copy(isSubmitting = true, errorText = null) }
        val finalFee = effectiveEnrollPrice(current)
        viewModelScope.launch {
            val actionType = if (course.isComingSoon) "Pre-Booking" else "Cohort Enrollment"
            val result = FormSubmitClient.submitEnquiry(
                subject = "$actionType: ${course.codeName} - ${current.name.trim()}",
                fields = mapOf(
                    "Action" to actionType,
                    "Program" to "${course.codeName} (${course.title})",
                    "Student Name" to current.name.trim(),
                    "Email" to current.email.trim(),
                    "Phone" to "+91 $digitsPhone",
                    "Batch Preference" to current.batchType,
                    "Promo Code" to current.promoCode.trim().uppercase().ifBlank { "None" },
                    "Final Fee (INR)" to "₹$finalFee"
                )
            )
            if (result.isSuccess) {
                _enrollState.update { it.copy(isSubmitting = false, submittedSuccess = true) }
            } else {
                _enrollState.update {
                    it.copy(
                        isSubmitting = false,
                        errorText = "Connection failed. Please retry or call +91 7398839769 directly."
                    )
                }
            }
        }
    }

    // Syllabus Modal
    fun openSyllabus(courseId: String = "ignite-1") {
        val course = CoursesRepository.findById(courseId)
        _syllabusState.update {
            it.copy(
                isOpen = true,
                selectedCourseId = course.id,
                searchQuery = "",
                expandedModuleIds = course.modules.firstOrNull()?.let { m -> setOf(m.id) } ?: emptySet()
            )
        }
    }

    fun closeSyllabus() {
        _syllabusState.update { it.copy(isOpen = false) }
    }

    fun selectSyllabusTrack(courseId: String) {
        val course = CoursesRepository.findById(courseId)
        _syllabusState.update {
            it.copy(
                selectedCourseId = course.id,
                searchQuery = "",
                expandedModuleIds = course.modules.firstOrNull()?.let { m -> setOf(m.id) } ?: emptySet()
            )
        }
    }

    fun updateSyllabusSearch(query: String) {
        _syllabusState.update { it.copy(searchQuery = query) }
    }

    fun toggleSyllabusModule(moduleId: Int) {
        _syllabusState.update { state ->
            val updated = if (moduleId in state.expandedModuleIds) {
                state.expandedModuleIds - moduleId
            } else {
                state.expandedModuleIds + moduleId
            }
            state.copy(expandedModuleIds = updated)
        }
    }

    fun expandOrCollapseAllSyllabus(expand: Boolean) {
        val course = CoursesRepository.findById(_syllabusState.value.selectedCourseId)
        _syllabusState.update {
            it.copy(expandedModuleIds = if (expand) course.modules.map { m -> m.id }.toSet() else emptySet())
        }
    }

    // Classroom actions
    fun setClassroomMode(mode: String, courseId: String? = null) {
        _classroomState.update { st ->
            val targetId = courseId ?: st.selectedCourseId
            val targetCourse = WebsiteAndCareerRepository.classroomCourses.firstOrNull { it.id == targetId }
                ?: WebsiteAndCareerRepository.classroomCourses.first()
            val firstMod = targetCourse.modules.firstOrNull()
            val firstLesson = firstMod?.lessons?.firstOrNull()?.title ?: st.activeLectureTitle
            st.copy(
                activeMode = mode,
                selectedCourseId = targetId,
                openModuleKey = if (courseId != null) (firstMod?.key ?: st.openModuleKey) else st.openModuleKey,
                activeLectureTitle = if (courseId != null) firstLesson else st.activeLectureTitle,
                resourceBanner = null
            )
        }
    }

    fun updateClassroomSearch(q: String) {
        _classroomState.update { it.copy(searchQuery = q) }
    }

    fun toggleClassroomSort() {
        _classroomState.update {
            it.copy(sortOrder = if (it.sortOrder == "oldest") "newest" else "oldest")
        }
    }

    fun setNotificationFilter(filter: String) {
        _classroomState.update { it.copy(notificationFilter = filter) }
    }

    fun markNotificationRead(id: Int) {
        _classroomState.update { it.copy(readNotificationIds = it.readNotificationIds + id) }
    }

    fun setHeatmapRange(range: String) {
        _classroomState.update { it.copy(heatmapRange = range) }
    }

    fun selectHeatmapDay(idx: Int) {
        _classroomState.update { it.copy(selectedHeatmapDay = idx) }
    }

    fun toggleLessonComplete(lessonTitle: String) {
        _classroomState.update { st ->
            val next = if (lessonTitle in st.completedLessons) {
                st.completedLessons - lessonTitle
            } else {
                st.completedLessons + lessonTitle
            }
            st.copy(completedLessons = next)
        }
    }

    fun selectLecture(moduleKey: String, lessonTitle: String) {
        _classroomState.update { it.copy(openModuleKey = moduleKey, activeLectureTitle = lessonTitle, isPlaying = true) }
    }

    fun toggleModuleAccordion(moduleKey: String) {
        _classroomState.update {
            it.copy(openModuleKey = if (it.openModuleKey == moduleKey) "" else moduleKey)
        }
    }

    fun togglePlayback() {
        _classroomState.update { it.copy(isPlaying = !it.isPlaying) }
    }

    fun setPlaybackSpeed(speed: Float) {
        _classroomState.update { it.copy(playbackSpeed = speed) }
    }

    fun setLectureTab(tab: String) {
        _classroomState.update { it.copy(activeTabUnderVideo = tab) }
    }

    fun updateNotes(text: String) {
        _classroomState.update { it.copy(personalNotes = text) }
    }

    fun sendDoubtChat(text: String) {
        if (text.isBlank()) return
        val newPost = ChatPost(System.currentTimeMillis(), "You (Student)", text.trim(), "Just now")
        _classroomState.update { it.copy(chatMessages = it.chatMessages + newPost) }
    }

    fun triggerResourceFeedback(message: String) {
        _classroomState.update { it.copy(resourceBanner = message) }
    }

    // Featured Projects actions
    fun selectProjectCategory(cat: String) {
        _projectsState.update { it.copy(selectedCategory = cat, visibleCount = 12) }
    }

    fun updateProjectSearch(q: String) {
        _projectsState.update { it.copy(searchQuery = q) }
    }

    fun toggleProjectLayout() {
        _projectsState.update { it.copy(isGridView = !it.isGridView) }
    }

    fun loadMoreProjects() {
        _projectsState.update { it.copy(visibleCount = it.visibleCount + 12) }
    }

    fun openProjectSandbox(project: FeaturedProject) {
        val defaultRoute = project.apiRoutes.firstOrNull() ?: "GET /api/health"
        _projectsState.update {
            it.copy(
                activeSandboxProject = project,
                selectedRouteIndex = 0,
                disabledFeatureIndices = emptySet(),
                sandboxResponseJson = FeaturedProjectsRepository.simulateApiCall(project, defaultRoute)
            )
        }
    }

    fun closeProjectSandbox() {
        _projectsState.update { it.copy(activeSandboxProject = null) }
    }

    fun toggleSandboxFeature(idx: Int) {
        _projectsState.update { st ->
            val next = if (idx in st.disabledFeatureIndices) st.disabledFeatureIndices - idx else st.disabledFeatureIndices + idx
            st.copy(disabledFeatureIndices = next)
        }
    }

    fun runSandboxRoute(idx: Int) {
        val project = _projectsState.value.activeSandboxProject ?: return
        val route = project.apiRoutes.getOrNull(idx) ?: return
        _projectsState.update {
            it.copy(
                selectedRouteIndex = idx,
                sandboxResponseJson = FeaturedProjectsRepository.simulateApiCall(project, route)
            )
        }
    }

    // Career actions
    fun setCareerFilters(category: String? = null, track: String? = null, location: String? = null, search: String? = null) {
        _careerState.update {
            it.copy(
                selectedCategory = category ?: it.selectedCategory,
                selectedTrack = track ?: it.selectedTrack,
                selectedLocation = location ?: it.selectedLocation,
                searchQuery = search ?: it.searchQuery
            )
        }
    }

    fun selectOrbitalRole(roleId: String) {
        _careerState.update { it.copy(orbitalRoleId = roleId) }
    }

    fun selectCareerWorkflowStage(stage: Int) {
        _careerState.update { it.copy(workflowStage = stage) }
    }

    fun openCareerApply(role: CareerRole) {
        _careerState.update {
            it.copy(
                applyModalRole = role,
                applyError = null,
                applySuccess = false
            )
        }
    }

    fun closeCareerApply() {
        _careerState.update { it.copy(applyModalRole = null, applyError = null) }
    }

    fun updateCareerApplyFields(name: String? = null, email: String? = null, phone: String? = null, portfolio: String? = null) {
        _careerState.update {
            it.copy(
                applicantName = name ?: it.applicantName,
                applicantEmail = email ?: it.applicantEmail,
                applicantPhone = phone ?: it.applicantPhone,
                portfolioUrl = portfolio ?: it.portfolioUrl,
                applyError = null
            )
        }
    }

    fun submitCareerApplication() {
        val st = _careerState.value
        val role = st.applyModalRole ?: return
        val digits = st.applicantPhone.filter { it.isDigit() }.takeLast(10)
        if (st.applicantName.trim().length < 2) {
            _careerState.update { it.copy(applyError = "Please enter your full name.") }
            return
        }
        if (!st.applicantEmail.contains("@")) {
            _careerState.update { it.copy(applyError = "Please enter a valid email.") }
            return
        }
        if (digits.length != 10) {
            _careerState.update { it.copy(applyError = "Please enter a valid 10-digit mobile number.") }
            return
        }
        _careerState.update { it.copy(isApplying = true, applyError = null) }
        viewModelScope.launch {
            val res = FormSubmitClient.submitEnquiry(
                subject = "Career Application: ${role.title} - ${st.applicantName.trim()}",
                fields = mapOf(
                    "Role" to role.title,
                    "Department" to role.department,
                    "Applicant" to st.applicantName.trim(),
                    "Email" to st.applicantEmail.trim(),
                    "Phone" to "+91 $digits",
                    "Portfolio / Resume" to st.portfolioUrl.ifBlank { "Not provided" }
                )
            )
            if (res.isSuccess) {
                _careerState.update { it.copy(isApplying = false, applySuccess = true) }
            } else {
                _careerState.update { it.copy(isApplying = false, applyError = "Network failed. Please retry or email thecodespark3464@gmail.com.") }
            }
        }
    }
}
