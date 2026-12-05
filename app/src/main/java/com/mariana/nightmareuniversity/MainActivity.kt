// MainActivity.kt
// Punto de entrada de la app. Android abre esta actividad al iniciar;
// aquí se aplica el tema oscuro y se carga la navegación con todas las pantallas.

package com.mariana.nightmareuniversity

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mariana.nightmareuniversity.navigation.AppNavigation
import com.mariana.nightmareuniversity.ui.theme.NightmareTheme

/**
 * Única actividad de la app. Toda la interfaz se dibuja con Jetpack Compose,
 * por eso solo necesita llamar a setContent.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Permite que el contenido use toda la pantalla, también detrás de las barras del sistema
        enableEdgeToEdge()
        // setContent define la interfaz con Compose (en lugar de usar archivos XML)
        setContent {
            // Aplica los colores del tema oscuro a toda la app
            NightmareTheme {
                // Contiene todas las pantallas y la barra inferior
                AppNavigation()
            }
        }
    }
}