// HomeScreen.kt
// Pantalla de Inicio: portada, información del juego, Top 3 de jugadores y equipo de desarrollo.

package com.mariana.nightmareuniversity.presentation.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.mariana.nightmareuniversity.components.*
import com.mariana.nightmareuniversity.data.SampleData
import com.mariana.nightmareuniversity.navigation.AppScreen
import com.mariana.nightmareuniversity.navigation.navigateToTab
import com.mariana.nightmareuniversity.ui.theme.AzulClaro

/**
 * Pantalla de Inicio.
 *
 * @param navController controlador para ir a Historia o Ranking desde los botones
 */
@Composable
fun HomeScreen(navController: NavHostController) {
    Column(Modifier.fillMaxSize()) {
        GameTopBar("Nightmare University", conLogo = true)
        Column(
            modifier = Modifier
                .weight(1f)
                // La pantalla hace scroll porque el contenido es largo
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Imagen de portada
            HeroIllustration()

            // Tarjeta informativa sobre el juego
            GameCard(Modifier.fillMaxWidth()) {
                SectionTitle("Despierta en la pesadilla")
                Text(
                    "La pesadilla solo se vive frente a una computadora. Desde aquí puedes descubrir su historia y seguir a los mejores jugadores.",
                    fontSize = 14.sp,
                    color = AzulClaro
                )
            }

            GameButton("Leer la historia", onClick = { navController.navigateToTab(AppScreen.Historia.route) })
            SectionTitle("Top 3 jugadores")
            // Muestra los 3 primeros del ranking (por ahora son datos de ejemplo)
            SampleData.ranking.take(3).forEachIndexed { i, jugador ->
                PlayerRow(i + 1, jugador.name, jugador.total)
            }
            TextButton(onClick = { navController.navigateToTab(AppScreen.Ranking.route) }) {
                Text("Ver ranking completo", color = AzulClaro, fontWeight = FontWeight.SemiBold)
            }
            // Sección con los integrantes del equipo de desarrollo
            TeamSection()
        }
    }
}
