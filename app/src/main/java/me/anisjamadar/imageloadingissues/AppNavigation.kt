package me.anisjamadar.imageloadingissues

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

sealed class Route(val name: String) {
    data object Main : Route("main")
    data object Next : Route("next")
}

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Route.Main.name
    ) {
        composable(
            route = Route.Main.name
        ) {
            MainScreen(
                onNavigateToNext = {
                    navController.navigate(Route.Next.name) {
                        popUpTo(Route.Main.name) {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable(
            route = Route.Next.name
        ) {
            NextScreen()
        }
    }
}