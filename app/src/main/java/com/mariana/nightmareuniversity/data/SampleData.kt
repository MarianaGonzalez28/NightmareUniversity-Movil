// SampleData.kt
// Datos de ejemplo de la app: jugadores del ranking y la historia de los dos niveles.
// Pendiente: cuando se conecte Firebase, el ranking se leerá de la base de datos del juego.

package com.mariana.nightmareuniversity.data

import androidx.annotation.DrawableRes
import com.mariana.nightmareuniversity.R

/**
 * Un jugador del ranking.
 *
 * @property name nombre que el jugador escribió al terminar el juego
 * @property total puntaje general: suma de los dos niveles (ya viene sumado)
 */
data class PlayerScore(
    val name: String,
    val total: Int   // puntaje general (Nivel 1 + Nivel 2), ya sumado
)

/**
 * Historia de un nivel.
 *
 * @property titulo título del nivel
 * @property texto relato del nivel
 * @property imagen imagen de fondo del nivel (id de res/drawable)
 */
data class NivelHistoria(
    val titulo: String,
    val texto: String,
    @DrawableRes val imagen: Int
)

/** Contiene los datos que usan las pantallas de Inicio, Ranking e Historia. */
object SampleData {
    // Jugadores de prueba; se reemplazarán por los puntajes finales que guarda el videojuego
    private val jugadores = listOf(
        PlayerScore("Jugador 1", 950),
        PlayerScore("Jugador 2", 920),
        PlayerScore("Jugador 3", 790),
        PlayerScore("Jugador 4", 750),
        PlayerScore("Jugador 5", 700),
        PlayerScore("Jugador 6", 590),
        PlayerScore("Jugador 7", 550),
        PlayerScore("Jugador 8", 270)
    )

    // Ranking general: ordenado de mayor a menor por el total
    val ranking: List<PlayerScore> = jugadores.sortedByDescending { it.total }

    // Historia de cada nivel (título, texto e imagen).
    // En los textos, \n significa salto de línea.
    val niveles = listOf(
        NivelHistoria(
            "El último recorrido",
            "Después de años de tareas, proyectos, desvelos y exámenes, Lira está a un paso de conseguir su título universitario. Sin embargo, esa noche, la universidad no parece ser la misma. Los edificios están sumidos en la oscuridad, los caminos parecen interminables y extrañas figuras deambulan por los alrededores.\n" +
                    "\n" +
                    "Entre fantasmas, trampas mortales y enormes precipicios, Lira deberá encontrar la manera de avanzar sin caer en las manos de aquello que ahora habita la universidad. Su única esperanza parece ser una misteriosa llave que se encuentra al final del recorrido. Pero esa llave no es una salida… es el comienzo de algo mucho peor.",
            R.drawable.fondo_n1
        ),
        NivelHistoria(
            "El precio de graduarse",
            "Al usar la llave, Lira es transportada al interior de uno de los edificios de la universidad. Lo que alguna vez fueron salones, pasillos y espacios de estudio ahora son ruinas. El lugar está lleno de peligros: fantasmas, zombis, trampas y abismos que parecen no tener fin.Lira tendrá que sobrevivir una vez más, enfrentándose a todo lo que se interponga en su camino. Sin embargo, al final del edificio la espera alguien que parece conocerla demasiado bien: un profesor.\n" +
                    "\n" +
                    "Él guarda el último obstáculo y, aparentemente, también su título universitario. Lira tendrá que enfrentarlo y derrotarlo si quiere terminar esta pesadilla y conseguir aquello por lo que tanto ha luchado.¿Será realmente el final de su carrera universitaria… o el examen más difícil de su vida?",
            R.drawable.fondo_n2
        )
    )
}