// AppScreen.kt
// Lista de las pantallas de la app. Cada una tiene una ruta (texto) que usa el sistema de navegación.

package com.mariana.nightmareuniversity.navigation

/** Pantallas de la app. Al ser una clase sellada, solo existen las que se declaran aquí. */
sealed class AppScreen(val route: String) {
    // Inicio de sesión (pantalla con la que arranca la app)
    object Login : AppScreen("login")
    // Creación de cuenta
    object Register : AppScreen("register")
    // Pestaña de inicio
    object Inicio : AppScreen("inicio")
    // Pestaña con la historia de los niveles
    object Historia : AppScreen("historia")
    // Pestaña con el ranking de jugadores
    object Ranking : AppScreen("ranking")
    // Pestaña con los datos de la cuenta
    object Perfil : AppScreen("perfil")
}