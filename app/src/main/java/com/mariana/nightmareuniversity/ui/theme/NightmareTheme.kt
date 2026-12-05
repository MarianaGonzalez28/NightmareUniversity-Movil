// NightmareTheme.kt
// Tema oscuro de la app (morados intensos, negro y azul frío).
// Define los colores y los aplica a todas las pantallas desde MainActivity.

package com.mariana.nightmareuniversity.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Paleta de colores de la app:
// Fondo: fondo general | Superficie: tarjetas y barras | Borde: contornos
// Primario: botones y pestaña activa | Acento: detalles resaltados
// AzulFrio, AzulClaro y AzulProfundo: azules para bordes, textos secundarios y recuadros
// Texto: color del texto principal
val Fondo = Color(0xFF0A0612)
val Superficie = Color(0xFF170E2B)
val Borde = Color(0xFF3A1678)
val Primario = Color(0xFF6B21D6)
val Acento = Color(0xFF9D5CFF)
val AzulFrio = Color(0xFF3F6FE0)
val AzulClaro = Color(0xFF8FB0FF)
val AzulProfundo = Color(0xFF121B3F)
val Texto = Color(0xFFE8E3F7)

// Esquema oscuro de Material 3 construido con la paleta de arriba
private val Esquema = darkColorScheme(
    primary = Primario,
    onPrimary = Color.White,
    secondary = AzulFrio,
    onSecondary = Color.White,
    background = Fondo,
    onBackground = Texto,
    surface = Superficie,
    onSurface = Texto,
    outline = Borde,
    error = Color(0xFFFF6B7A)
)

/** Aplica el tema de la app a todo el contenido que reciba. */
@Composable
fun NightmareTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Esquema, content = content)
}