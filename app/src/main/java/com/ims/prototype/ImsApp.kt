package com.ims.prototype

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ims.prototype.data.AppRepository
import com.ims.prototype.navigation.AppRoute
import com.ims.prototype.ui.screens.AttendanceScreen
import com.ims.prototype.ui.screens.DashboardScreen
import com.ims.prototype.ui.screens.HrScreen
import com.ims.prototype.ui.screens.LoginScreen
import com.ims.prototype.ui.screens.ManagementScreen
import com.ims.prototype.ui.screens.SettingsScreen
import com.ims.prototype.ui.screens.StubScreen

@Composable
fun ImsApp() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoute.Login.route
    ) {
        composable(AppRoute.Login.route) {
            LoginScreen(
                onLoginSuccess = { role ->
                    navController.navigate("${AppRoute.Dashboard.route}/$role") {
                        popUpTo(AppRoute.Login.route) { inclusive = true }
                        launchSingleTop = true
                    }
                }
            )
        }
        composable("${AppRoute.Dashboard.route}/{role}") { backStack ->
            val role = backStack.arguments?.getString("role").orEmpty()
            DashboardScreen(
                role = role,
                onOpenHr = { tab -> navController.navigate("${AppRoute.Hr.route}/$tab") },
                onOpenAttendance = { navController.navigate(AppRoute.Attendance.route) },
                onOpenSettings = { navController.navigate(AppRoute.Settings.route) },
                onOpenManagement = { navController.navigate(AppRoute.Management.route) },
                onOpenStub = { moduleKey -> navController.navigate("${AppRoute.Stub.route}/$moduleKey") },
                onLogout = {
                    AppRepository.logout()
                    navController.navigate(AppRoute.Login.route) {
                        popUpTo(AppRoute.Login.route) { inclusive = true }
                    }
                }
            )
        }
        composable("${AppRoute.Hr.route}/{tab}") { backStack ->
            val tab = backStack.arguments?.getString("tab") ?: "Leaves"
            HrScreen(onBack = { navController.popBackStack() }, defaultTab = tab)
        }
        composable(AppRoute.Attendance.route) {
            AttendanceScreen(onBack = { navController.popBackStack() })
        }
        composable(AppRoute.Settings.route) {
            SettingsScreen(
                onBack = { navController.popBackStack() },
                onLogout = {
                    AppRepository.logout()
                    navController.navigate(AppRoute.Login.route) {
                        popUpTo(AppRoute.Login.route) { inclusive = true }
                    }
                }
            )
        }
        composable("${AppRoute.Stub.route}/{moduleKey}") { backStack ->
            val moduleKey = backStack.arguments?.getString("moduleKey").orEmpty()
            StubScreen(moduleKey = moduleKey, onBack = { navController.popBackStack() })
        }
        composable(AppRoute.Management.route) {
            ManagementScreen(onBack = { navController.popBackStack() })
        }
    }
}
