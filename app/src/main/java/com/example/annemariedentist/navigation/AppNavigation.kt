package com.example.annemariedentist.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.annemariedentist.view.HomeScreen
import com.example.annemariedentist.view.LoginScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Login.route
    ) {

        composable(Screen.Home.route) {
            HomeScreen(navController)
        }

        composable(Screen.Login.route) {
            LoginScreen(navController)
        }
    }
}