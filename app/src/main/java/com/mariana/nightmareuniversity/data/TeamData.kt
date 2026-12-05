// TeamData.kt
// Datos del equipo de desarrollo que se muestra en la pantalla de Inicio.

package com.mariana.nightmareuniversity.data

/**
 * Un integrante del equipo.
 *
 * @property nombre nombre completo
 * @property rol puesto o función dentro del proyecto
 * @property foto nombre del archivo de la foto en res/drawable (sin extensión)
 */
data class Integrante(
    val nombre: String,
    val rol: String,
    val foto: String   // nombre del archivo en res/drawable, sin extensión
)

/** Lista de los integrantes. Para cambiar un nombre, un rol o una foto, edita aquí. */
object TeamData {
    val equipo = listOf(
        Integrante("Emiliano Chávez Manriquez", "Programador principal / Desarrollador", "emiliano"),
        Integrante("Hector Manuel Real Jaimes", "Segundo programador / Desarrollador", "hector"),
        Integrante("Victor Hugo Gaona Tapia", "Diseñador gráfico / Ilustrador", "victor"),
        Integrante("Mariana Edith González Ponce", "Programadora web y móvil", "mariana")
    )
}