package com.example.obfuscatormaster.ui.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home_screen")
    object Obfuscator : Screen("obfuscator_screen")
    object Validator : Screen("validator_screen")
}