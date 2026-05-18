package com.ims.prototype.navigation

sealed class AppRoute(val route: String) {
    data object Login : AppRoute("login")
    data object Dashboard : AppRoute("dashboard")
    data object Hr : AppRoute("hr")
    data object Attendance : AppRoute("attendance")
    data object Settings : AppRoute("settings")
    data object Stub : AppRoute("stub")
    data object Management : AppRoute("management")
}
