// TeamSection.kt
// Sección "Equipo de desarrollo" de la pantalla de Inicio.
// Muestra a los integrantes en tarjetas de dos columnas; los datos salen de TeamData.kt.

package com.mariana.nightmareuniversity.components


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mariana.nightmareuniversity.data.Integrante
import com.mariana.nightmareuniversity.data.TeamData
import com.mariana.nightmareuniversity.ui.theme.Acento
import com.mariana.nightmareuniversity.ui.theme.AzulClaro
import com.mariana.nightmareuniversity.ui.theme.Primario

/** Título de la sección y cuadrícula de tarjetas con los integrantes del equipo. */
@Composable
fun TeamSection() {
    SectionTitle("Equipo de desarrollo")
    // chunked(2) separa la lista en filas de 2 integrantes para formar dos columnas
    TeamData.equipo.chunked(2).forEach { fila ->
        Row(
            modifier = Modifier
                .fillMaxWidth()
                // Hace que las dos tarjetas de la misma fila midan lo mismo de alto
                .height(IntrinsicSize.Max),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            fila.forEach { MemberCard(it, Modifier.weight(1f).fillMaxHeight()) }
        }
    }
}

/** Tarjeta de un integrante: foto circular, nombre y rol. */
@Composable
private fun MemberCard(integrante: Integrante, modifier: Modifier = Modifier) {
    GameSurface(modifier) {
        Column(
            modifier = Modifier.padding(14.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            FotoIntegrante(integrante.nombre, integrante.foto, 72.dp)
            Text(integrante.nombre, fontSize = 14.sp, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
            Text(integrante.rol, fontSize = 12.sp, color = AzulClaro, textAlign = TextAlign.Center)
        }
    }
}

/**
 * Foto circular del integrante.
 * Busca la imagen por nombre en res/drawable; si todavía no existe, muestra la inicial del nombre.
 *
 * @param nombre nombre del integrante (también se usa para la inicial)
 * @param foto nombre del archivo en res/drawable, sin extensión
 * @param size diámetro del círculo
 */
@Composable
private fun FotoIntegrante(nombre: String, foto: String, size: Dp) {
    val context = LocalContext.current
    // getIdentifier busca la imagen por su nombre; devuelve 0 si no la encuentra
    val id = remember(foto) { context.resources.getIdentifier(foto, "drawable", context.packageName) }

    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Primario)
            .border(2.dp, Acento, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        // Si la foto existe se muestra; si no, se muestra la inicial del nombre
        if (id != 0) {
            Image(
                painter = painterResource(id),
                contentDescription = nombre,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        } else {
            Text(nombre.first().toString(), fontSize = (size.value / 2).sp, fontWeight = FontWeight.Bold)
        }
    }
}