package com.example.annemariedentist.view

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.ChatBubble
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.*

data class NavItem(
    val label: String,
    val icon:  ImageVector,
    val route: String
)

val navItems = listOf(
    NavItem("Hjem",     Icons.Default.Home,          "home"),
    NavItem("Aftaler",  Icons.Default.CalendarMonth, "appointments"),
    NavItem("Chat",     Icons.Default.ChatBubble,    "chat"),
    NavItem("Profil",   Icons.Default.Person,        "profile")
)

@Composable
fun MainScreen(rootNavController: NavController) {

    val innerNavController = rememberNavController()
    val backStackEntry     by innerNavController.currentBackStackEntryAsState()
    val aktivRute          = backStackEntry?.destination?.route

    Scaffold(
        containerColor = BlueMain,
        bottomBar = {
            NavigationBar(
                containerColor = Color.White,
                tonalElevation = 0.dp
            ) {
                navItems.forEach { item ->
                    NavigationBarItem(
                        selected = aktivRute == item.route,
                        onClick  = {
                            innerNavController.navigate(item.route) {
                                popUpTo(innerNavController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState    = true
                            }
                        },
                        icon = {
                            Icon(
                                imageVector        = item.icon,
                                contentDescription = item.label
                            )
                        },
                        label = {
                            Text(item.label, fontSize = 11.sp)
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor   = BlueMain,
                            selectedTextColor   = BlueMain,
                            unselectedIconColor = Color.Gray,
                            unselectedTextColor = Color.Gray,
                            indicatorColor      = Color(0xFFE6F1FB)
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController    = innerNavController,
            startDestination = "home",
            modifier         = Modifier.padding(innerPadding)
        ) {
            composable("home")         { HomeScreen(rootNavController) }
            composable("appointments") { AppointmentsScreen(rootNavController) }
            composable("chat")         { ChatScreen(rootNavController) }
            composable("profile")      { ProfileScreen(rootNavController) }
        }
    }
}