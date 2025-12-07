package com.example.obfuscatormaster.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.obfuscatormaster.ui.features.home.HomeScreen
import com.example.obfuscatormaster.ui.features.obfuscator.ObfuscatorScreen
import com.example.obfuscatormaster.ui.features.validator.ValidatorScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToObfuscator = { navController.navigate(Screen.Obfuscator.route) },
                onNavigateToValidator = { navController.navigate(Screen.Validator.route) }
            )
        }

        composable(Screen.Obfuscator.route) {
            ObfuscatorScreen()
        }

        composable(Screen.Validator.route) {
            ValidatorScreen()
        }
    }
}