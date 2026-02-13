package com.aac.ai_integratedaacapplication.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.aac.ai_integratedaacapplication.screens.DashboardScreen
import com.aac.ai_integratedaacapplication.screens.HomeScreen
import com.aac.ai_integratedaacapplication.screens.LanguageSelectionScreen
import com.aac.ai_integratedaacapplication.screens.LoadingScreen
import com.aac.ai_integratedaacapplication.screens.RegistrationScreen
import com.aac.ai_integratedaacapplication.screens.SettingsScreen
import com.aac.ai_integratedaacapplication.screens.TalkNowScreen
import com.aac.ai_integratedaacapplication.screens.WelcomeScreen

@Composable
fun AACNavGraph(
    navController: NavHostController = rememberNavController(),
    onQuit: () -> Unit = {}
) {
    NavHost(
        navController = navController,
        startDestination = Route.Loading.path
    ) {
        composable(Route.Loading.path) {
            LoadingScreen(onContinue = {
                navController.navigate(Route.Welcome.path) { popUpTo(Route.Loading.path) { inclusive = true } }
            })
        }
        composable(Route.Welcome.path) {
            WelcomeScreen(onContinue = {
                navController.navigate(Route.LanguageSelection.path) { popUpTo(Route.Welcome.path) { inclusive = true } }
            })
        }
        composable(Route.LanguageSelection.path) {
            LanguageSelectionScreen(
                onNext = {
                    navController.navigate(Route.Registration.path) { popUpTo(Route.LanguageSelection.path) { inclusive = true } }
                }
            )
        }
        composable(Route.Registration.path) {
            RegistrationScreen(onAccountCreated = {
                navController.navigate(Route.Home.path) { popUpTo(0) { inclusive = true } }
            })
        }
        composable(Route.Home.path) {
            HomeScreen(
                onTalkNow = { navController.navigate(Route.TalkNow.path) },
                onDashboard = { navController.navigate(Route.Dashboard.path) },
                onSettings = { navController.navigate(Route.Settings.path) },
                onQuit = onQuit
            )
        }
        composable(Route.TalkNow.path) {
            TalkNowScreen(onBack = { navController.popBackStack() })
        }
        composable(Route.Dashboard.path) {
            DashboardScreen(onBack = { navController.popBackStack() })
        }
        composable(Route.Settings.path) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}
