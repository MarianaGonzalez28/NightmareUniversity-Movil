// StoryScreen.kt
// Pantalla de Historia: muestra la imagen, el título y el relato de cada nivel.

package com.mariana.nightmareuniversity.presentation.story

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mariana.nightmareuniversity.components.*
import com.mariana.nightmareuniversity.data.SampleData
import com.mariana.nightmareuniversity.ui.theme.AzulFrio
import com.mariana.nightmareuniversity.ui.theme.AzulProfundo

/** Pantalla de Historia. Permite cambiar entre el Nivel 1 y el Nivel 2. */
@Composable
fun StoryScreen() {
    // Nivel que se está leyendo: 0 = Nivel 1, 1 = Nivel 2 (se conserva al girar la pantalla)
    var nivel by rememberSaveable { mutableIntStateOf(0) }
    val forma = RoundedCornerShape(8.dp)
    // Título, texto e imagen del nivel seleccionado
    val actual = SampleData.niveles[nivel]

    Column(Modifier.fillMaxSize()) {
        GameTopBar("Historia", conLogo = true)
        Column(
            modifier = Modifier.weight(1f).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Botones para cambiar de nivel
            LevelTabs(listOf("Nivel 1", "Nivel 2"), nivel) { nivel = it }

            // Ilustración del nivel
            Image(
                painter = painterResource(actual.imagen),
                contentDescription = actual.titulo,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .clip(forma)
                    .border(2.dp, AzulFrio, forma)
            )

            Text(actual.titulo, fontSize = 20.sp, fontWeight = FontWeight.Bold)

            // El texto puede ser largo, por eso tiene su propio scroll
            Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                Text(actual.texto, fontSize = 15.sp, lineHeight = 22.sp)
            }

            // Botones para pasar de un nivel a otro; se desactivan en los extremos
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                GameButton("Anterior", { nivel = 0 }, Modifier.weight(1f), enabled = nivel > 0, outlined = true)
                GameButton("Siguiente", { nivel = 1 }, Modifier.weight(1f), enabled = nivel < 1)
            }
        }
    }
}