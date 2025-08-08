package com.example.fintechapp.navigation


import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.fintechapp.data.UserPreferences
import com.example.fintechapp.ui.screens.*
import com.example.fintechapp.ui.screens.auth.LoginScreen
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.Flow
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.runtime.collectAsState

@Composable
fun NavGraph(navController: NavHostController) {
    val context = LocalContext.current
    val userPrefs = remember { UserPreferences(context) }

    // Start with splash screen always
    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(
                navController = navController,
                userPrefs = userPrefs
            )
        }
        composable("onboarding") {
            OnboardingScreen(
                navController = navController,
                userPreferences = userPrefs
            )
        }
        composable("home") { HomeScreen(navController) }


    }
}