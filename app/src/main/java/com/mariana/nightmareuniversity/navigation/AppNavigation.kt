package com.mariana.nightmareuniversity.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.mariana.nightmareuniversity.components.GameBottomBar
import com.mariana.nightmareuniversity.presentation.auth.LoginScreen
import com.mariana.nightmareuniversity.presentation.auth.RegisterScreen
import com.mariana.nightmareuniversity.presentation.home.HomeScreen
import com.mariana.nightmareuniversity.presentation.profile.ProfileScreen
import com.mariana.nightmareuniversity.presentation.ranking.RankingScreen
import com.mariana.nightmareuniversity.presentation.story.StoryScreen
import com.mariana.nightmareuniversity.ui.theme.Fondo

private val tabs = listOf(
    AppScreen.Inicio.route to "Inicio",
    AppScreen.Historia.route to "Historia",
    AppScreen.Ranking.route to "Ranking",
    AppScreen.Perfil.route to "Perfil"
)

fun NavHostController.navigateToTab(route: String) {
    navigate(route) {
        popUpTo(AppScreen.Inicio.route) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        containerColor = Fondo,
        bottomBar = {
            if (tabs.any { it.first == currentRoute }) {
                GameBottomBar(
                    items = tabs,
                    currentRoute = currentRoute,
                    onSelect = { navController.navigateToTab(it) }
                )
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = AppScreen.Login.route,
            modifier = Modifier.padding(padding)
        ) {
            composable(AppScreen.Login.route) { LoginScreen(navController) }
            composable(AppScreen.Register.route) { RegisterScreen(navController) }
            composable(AppScreen.Inicio.route) { HomeScreen(navController) }
            composable(AppScreen.Historia.route) { StoryScreen() }
            composable(AppScreen.Ranking.route) { RankingScreen() }
            composable(AppScreen.Perfil.route) { ProfileScreen(navController) }
        }
    }
}