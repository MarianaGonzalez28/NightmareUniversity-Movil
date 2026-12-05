package com.mariana.nightmareuniversity.data

data class Integrante(
    val nombre: String,
    val rol: String,
    val foto: String   // nombre del archivo en res/drawable, sin extensión
)

object TeamData {
    val equipo = listOf(
        Integrante("Emiliano Chávez Manriquez", "Programador principal / Desarrollador", "emiliano"),
        Integrante("Hector Manuel Real Jaimes", "Segundo programador / Desarrollador", "hector"),
        Integrante("Victor Hugo Gaona Tapia", "Diseñador gráfico / Ilustrador", "victor"),
        Integrante("Mariana Edith González Ponce", "Programadora web y móvil", "mariana")
    )
}