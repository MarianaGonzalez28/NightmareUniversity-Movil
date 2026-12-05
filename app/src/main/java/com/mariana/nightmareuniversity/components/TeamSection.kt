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

@Composable
fun TeamSection() {
    SectionTitle("Equipo de desarrollo")
    TeamData.equipo.chunked(2).forEach { fila ->
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(IntrinsicSize.Max),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            fila.forEach { MemberCard(it, Modifier.weight(1f).fillMaxHeight()) }
        }
    }
}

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

@Composable
private fun FotoIntegrante(nombre: String, foto: String, size: Dp) {
    val context = LocalContext.current
    val id = remember(foto) { context.resources.getIdentifier(foto, "drawable", context.packageName) }

    Box(
        modifier = Modifier
            .size(size)
            .clip(CircleShape)
            .background(Primario)
            .border(2.dp, Acento, CircleShape),
        contentAlignment = Alignment.Center
    ) {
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