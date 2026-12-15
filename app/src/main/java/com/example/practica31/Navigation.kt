package com.example.practica31

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun Navigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.ScreenA.route
    ) {
        composable(Routes.ScreenA.route) {
            ScreenA(navController)
        }

        composable(Routes.ScreenB.route) { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            ScreenB(name)
        }
    }
}