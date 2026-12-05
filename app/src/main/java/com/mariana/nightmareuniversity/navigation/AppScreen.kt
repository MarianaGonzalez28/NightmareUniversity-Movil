package com.mariana.nightmareuniversity.navigation

sealed class AppScreen(val route: String) {
    object Login : AppScreen("login")
    object Register : AppScreen("register")
    object Inicio : AppScreen("inicio")
    object Historia : AppScreen("historia")
    object Ranking : AppScreen("ranking")
    object Perfil : AppScreen("perfil")
}