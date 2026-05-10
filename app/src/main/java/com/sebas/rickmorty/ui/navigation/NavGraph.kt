package com.sebas.rickmorty.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.sebas.rickmorty.ui.characters.CharactersView

@Composable
fun SetupNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Characters.route
    ) {
        composable(route = Screen.Characters.route) {
            CharactersView(
                //onNavigateToProfile = { navController.navigate(Screen.Profile.route) },
                //onNavigateToFavorites = { navController.navigate(Screen.Favorites.route) },
            )
        }
    }
}