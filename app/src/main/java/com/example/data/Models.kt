package com.example.data

import androidx.annotation.DrawableRes

data class ModuleItem(
    val id: Int,
    val name: String,
    val title: String,
    val desc: String,
    val topics: List<String>
)

data class CoursePrerequisites(
    val level: String,
    val duration: String,
    val schedule: String,
    val language: String,
    val classType: String,
    val highlights: List<String>
)

data class ComparisonPoints(
    val positive: List<String>,
    val negative: List<String>
)

data class ProductArchitectureHighlight(
    val title: String,
    val desc: String
)

data class ProductModule(
    val number: Int,
    val title: String,
    val items: List<String>,
    val note: String? = null
)

data class CourseProduct(
    val id: String,
    val name: String,
    val badge: String,
    val tagline: String,
    val description: String,
    val techStack: List<String>,
    val architectureHighlights: List<ProductArchitectureHighlight>,
    val modules: List<ProductModule>
)

data class DsaProblem(
    val id: Int,
    val problem: String,
    val difficulty: String,
    val pattern: String
)

data class DsaTopicModule(
    val id: Int,
    val title: String,
    val badge: String,
    val concepts: List<String>,
    val problems: List<DsaProblem>
)

data class DsaJavaCohort(
    val title: String,
    val subtitle: String,
    val overviewHighlights: List<String>,
    val bonusSheets: List<String>,
    val topics: List<DsaTopicModule>
)

data class DataAnalyticsCapstone(
    val id: String,
    val title: String,
    val domain: String,
    val description: String,
    val tools: List<String>,
    val deliverables: List<String>
)

data class Course(
    val id: String,
    val codeName: String,
    val title: String,
    val subtitle: String,
    val kicker: String,
    val price: Int,
    val originalPrice: Int,
    val discountBadge: String,
    val duration: String,
    val hours: String,
    val modulesCount: String,
    val questionsCount: String,
    val tags: List<String>,
    val weeksBadge: String,
    val enrolledCount: String,
    val isLive: Boolean,
    val isPopular: Boolean,
    val isComingSoon: Boolean,
    val statusText: String,
    @DrawableRes val posterRes: Int,
    @DrawableRes val instructorRes: Int,
    val instructorName: String,
    val prerequisites: CoursePrerequisites,
    val modules: List<ModuleItem>,
    val comparisonPoints: ComparisonPoints? = null,
    val productsBreakdown: List<CourseProduct> = emptyList(),
    val dsaJavaCohort: DsaJavaCohort? = null,
    val capstonesBreakdown: List<DataAnalyticsCapstone> = emptyList()
)

data class SummerDayPhase(
    val days: String,
    val phase: String,
    val details: String
)

data class SummerMajorProject(
    val name: String,
    val desc: String,
    val deliverables: List<String>
)

data class SummerTrack(
    val id: String,
    val shortName: String,
    val title: String,
    val badge: String,
    val idealFor: String,
    val stack: List<String>,
    val minorProjects: List<String>,
    val majorProject: SummerMajorProject,
    val dayPlan: List<SummerDayPhase>
)

data class DayRoadmapPhase(
    val days: String,
    val step: String,
    val title: String,
    val summary: String,
    val outcomes: List<String>
)

data class EligibilityItem(
    val degree: String,
    val branches: String,
    val years: String,
    val compliance: String
)

data class DeliverableKitItem(
    val tag: String,
    val title: String,
    val desc: String
)

data class TrainingModeItem(
    val id: String,
    val badge: String,
    val title: String,
    val subtitle: String,
    val points: List<String>
)

data class BatchTimingItem(
    val slot: String,
    val time: String,
    val mode: String
)

data class CategorizedFaq(
    val category: String,
    val question: String,
    val answer: String
)

data class Testimonial(
    val id: String,
    val name: String,
    val role: String,
    val company: String,
    val rating: Double,
    val text: String,
    @DrawableRes val avatarRes: Int
)

data class FaqItem(
    val id: String,
    val question: String,
    val answer: String
)

data class YoutubeVideo(
    val id: String,
    val title: String,
    val views: String,
    val likes: String,
    val duration: String,
    val category: String,
    val url: String,
    @DrawableRes val thumbnailRes: Int
)

data class GalleryItem(
    val id: String,
    val title: String,
    val category: String,
    val desc: String,
    @DrawableRes val imageRes: Int
)

data class ChatMessagePreview(
    val sender: String,
    val isLeader: Boolean,
    val text: String
)

data class FounderTabContent(
    val id: String,
    val label: String,
    val heading: String,
    val paragraph: String,
    val messages: List<ChatMessagePreview>
)

data class FacultyMember(
    val id: String,
    val name: String,
    val role: String,
    val department: String,
    val experience: String,
    val quote: String,
    @DrawableRes val photoRes: Int,
    val skills: List<String>
)

data class FeaturedProject(
    val id: String,
    val index: Int,
    val slug: String,
    val title: String,
    val category: String,
    val summary: String,
    val techStack: List<String>,
    val leadEngineer: String,
    val cohort: String,
    val liveDomain: String,
    @DrawableRes val thumbnailRes: Int,
    val isExternalLive: Boolean,
    val responseLatency: String,
    val uptime: String,
    val features: List<String>,
    val apiRoutes: List<String>
)

data class CareerRole(
    val id: String,
    val title: String,
    val department: String,
    val track: String,
    val category: String,
    val location: String,
    val type: String,
    val experience: String,
    val compensation: String,
    val skills: List<String>,
    val summary: String,
    val highlights: List<String>
)

data class AlumniPlacement(
    val name: String,
    val company: String,
    val packageLpa: String,
    @DrawableRes val photoRes: Int
)

data class BootcampModule(
    val id: String,
    val label: String,
    val code: String,
    val title: String,
    val projects: String,
    val duration: String,
    val desc: String,
    val subtopics: List<String>,
    val dbTitle: String,
    val dbPoints: List<String>
)

data class BootcampProject(
    val title: String,
    val repoTag: String,
    val heading: String,
    val stack: String,
    val footer: String,
    val desc: String
)

data class ClassroomLesson(
    val title: String,
    val duration: String
)

data class ClassroomModule(
    val key: String,
    val title: String,
    val lessons: List<ClassroomLesson>
)

data class ClassroomCourse(
    val id: String,
    val title: String,
    val enrolledDate: String,
    val enrolledTimestamp: Int,
    val badge: String,
    val progressPercent: Float,
    val modulesCompleted: Int,
    val totalModules: Int,
    val subModulesCompleted: Int,
    val totalSubModules: Int,
    val score: String,
    @DrawableRes val imageRes: Int,
    val isLiveRecording: Boolean,
    val codeTitle: String,
    val codeSnippet: String,
    val starterFile: String,
    val slidesFile: String,
    val modules: List<ClassroomModule>
)

data class StudioNotification(
    val id: Int,
    val courseId: String,
    val program: String,
    val title: String,
    val detail: String,
    val time: String
)

data class ChatPost(
    val id: Long,
    val user: String,
    val text: String,
    val time: String,
    val isMentor: Boolean = false
)

data class OfflineTrackCard(
    val id: String,
    val category: String,
    val title: String,
    val badge: String,
    val desc: String,
    val mentors: String,
    @DrawableRes val imageRes: Int
)

data class DifferenceSheet(
    val id: String,
    val title: String,
    val desc: String,
    val points: List<String>,
    val caption: String,
    @DrawableRes val imageRes: Int
)

data class JourneyStep(
    val num: String,
    val title: String,
    val desc: String
)
