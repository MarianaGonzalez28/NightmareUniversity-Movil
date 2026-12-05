// AppNavigation.kt
// Navegación de la app: define qué pantalla se muestra en cada ruta y cuándo aparece la barra inferior.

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

// Pestañas de la barra inferior: cada par es (ruta, texto que se muestra)
private val tabs = listOf(
    AppScreen.Inicio.route to "Inicio",
    AppScreen.Historia.route to "Historia",
    AppScreen.Ranking.route to "Ranking",
    AppScreen.Perfil.route to "Perfil"
)

/**
 * Cambia de pestaña sin acumular pantallas en el historial.
 * popUpTo regresa a Inicio, launchSingleTop evita duplicar la pantalla y
 * restoreState recupera lo que el usuario tenía en esa pestaña.
 */
fun NavHostController.navigateToTab(route: String) {
    navigate(route) {
        popUpTo(AppScreen.Inicio.route) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}

/** Estructura principal de la app: contiene la barra inferior y las pantallas. */
@Composable
fun AppNavigation() {
    // Controlador que maneja el historial de pantallas
    val navController = rememberNavController()
    // Pantalla actual; se actualiza cada vez que el usuario cambia de pantalla
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        containerColor = Fondo,
        // La barra inferior solo aparece en las 4 pestañas principales, no en Login ni en Registro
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
            // La app arranca en la pantalla de Login
            startDestination = AppScreen.Login.route,
            modifier = Modifier.padding(padding)
        ) {
            // Cada composable() relaciona una ruta con la pantalla que se debe mostrar
            composable(AppScreen.Login.route) { LoginScreen(navController) }
            composable(AppScreen.Register.route) { RegisterScreen(navController) }
            composable(AppScreen.Inicio.route) { HomeScreen(navController) }
            composable(AppScreen.Historia.route) { StoryScreen() }
            composable(AppScreen.Ranking.route) { RankingScreen() }
            // Perfil recibe el navController para poder cerrar sesión y volver al Login
            composable(AppScreen.Perfil.route) { ProfileScreen(navController) }
        }
    }
}