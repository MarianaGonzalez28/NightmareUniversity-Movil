package com.mariana.nightmareuniversity.presentation.ranking

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mariana.nightmareuniversity.components.*
import com.mariana.nightmareuniversity.data.PlayerScore
import com.mariana.nightmareuniversity.data.SampleData
import com.mariana.nightmareuniversity.ui.theme.AzulClaro

@Composable
fun RankingScreen() {
    val lista = SampleData.ranking
    val hayPodio = lista.size >= 3
    val resto = if (hayPodio) lista.drop(3) else lista
    val inicio = if (hayPodio) 4 else 1

    Column(Modifier.fillMaxSize()) {
        GameTopBar("Ranking", conLogo = true)
        Column(
            modifier = Modifier.weight(1f).padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                "Puntaje general (Nivel 1 + Nivel 2)",
                fontSize = 13.sp,
                color = AzulClaro
            )

            if (hayPodio) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.Bottom
                ) {
                    Podium(2, lista[1], 70.dp, Modifier.weight(1f))
                    Podium(1, lista[0], 100.dp, Modifier.weight(1f))
                    Podium(3, lista[2], 56.dp, Modifier.weight(1f))
                }
            }

            Column(
                modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                resto.forEachIndexed { i, jugador ->
                    PlayerRow(i + inicio, jugador.name, jugador.total)
                }
            }
        }
    }
}

@Composable
private fun Podium(posicion: Int, jugador: PlayerScore, alto: Dp, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Avatar(40.dp)
        Text(jugador.name, fontSize = 13.sp, color = AzulClaro)
        GameSurface(Modifier.fillMaxWidth().height(alto)) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text("$posicion", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Text(jugador.total.formatoPuntos(), fontSize = 13.sp, color = AzulClaro)
            }
        }
    }
}