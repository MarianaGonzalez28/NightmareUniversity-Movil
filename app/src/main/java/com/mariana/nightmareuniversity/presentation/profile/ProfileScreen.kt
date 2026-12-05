// ProfileScreen.kt
// Pantalla de Perfil: avatar, nombre, fecha de registro y botón para cerrar sesión.
// No muestra puntajes porque la cuenta no está ligada a los jugadores del videojuego.

package com.mariana.nightmareuniversity.presentation.profile

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.mariana.nightmareuniversity.components.*
import com.mariana.nightmareuniversity.data.UserSession
import com.mariana.nightmareuniversity.navigation.AppScreen
import com.mariana.nightmareuniversity.ui.theme.AzulClaro

/**
 * Pantalla de Perfil.
 *
 * @param navController controlador para regresar al Login al cerrar sesión
 */
@Composable
fun ProfileScreen(navController: NavHostController) {
    Column(Modifier.fillMaxSize()) {
        GameTopBar("Perfil", conLogo = true)
        Column(
            modifier = Modifier
                .weight(1f)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Avatar por defecto
                Avatar(72.dp)
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    // Si no hay un nombre guardado se muestra "Jugador"
                    Text(UserSession.nombre.ifBlank { "Jugador" }, fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    Text("Miembro desde ${UserSession.miembroDesde}", fontSize = 13.sp, color = AzulClaro)
                }
            }

            // Aclara que la cuenta no está ligada a los puntajes del ranking
            GameCard(Modifier.fillMaxWidth()) {
                SectionTitle("Sobre tu cuenta")
                Text(
                    "Tu cuenta es solo para entrar a la app. Los puntajes del ranking se registran con el nombre que pongas al terminar el juego en la computadora.",
                    fontSize = 14.sp,
                    color = AzulClaro
                )
            }

            GameButton(
                text = "Cerrar sesión",
                outlined = true,
                onClick = {
                    // TODO: aquí también borra la sesión guardada cuando tengas login real
                    navController.navigate(AppScreen.Login.route) {
                        // Borra todo el historial para que, al presionar atrás, no se regrese a la app sin sesión
                        popUpTo(navController.graph.id) { inclusive = true }
                    }
                }
            )
        }
    }
}