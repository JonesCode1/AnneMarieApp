package com.example.annemariedentist.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.*
import com.example.annemariedentist.view.LoginScreen
import com.example.annemariedentist.view.MainScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController    = navController,
        startDestination = Screen.Login.route
    ) {
        composable(Screen.Login.route) {
            LoginScreen(navController)
        }
        composable(Screen.Home.route) {
            MainScreen(navController)
        }
    }
}