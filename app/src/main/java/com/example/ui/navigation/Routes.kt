package com.example.ui.navigation

object Routes {
    const val ROUTE_HOME = "home"
    const val ROUTE_COURSES = "courses"
    const val ROUTE_COURSE_DETAIL = "course_detail"
    const val ROUTE_BOOTCAMP = "bootcamp"
    const val ROUTE_CLASSROOM = "classroom"
    const val ROUTE_OFFLINE = "offline"
    const val ROUTE_PROJECTS = "projects"
    const val ROUTE_CAREER = "career"

    fun courseDetail(courseId: String): String = "$ROUTE_COURSE_DETAIL/$courseId"
}
