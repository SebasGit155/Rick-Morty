package com.sebas.rickmorty.ui.navigation

sealed class Screen(val route: String) {
    object Characters : Screen("characters")
}