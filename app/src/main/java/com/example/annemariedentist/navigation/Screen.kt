package com.example.annemariedentist.navigation

sealed class Screen(val route: String) {

    object Home : Screen("home")

    object Login : Screen("profile")
}