// UserSession.kt
// Guarda en memoria los datos de la persona que inició sesión, para mostrarlos en el Perfil.

package com.mariana.nightmareuniversity.data


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.time.LocalDate
import java.time.format.DateTimeFormatter

/**
 * Sesión del usuario. Es un objeto único (singleton), así que cualquier pantalla puede leerlo.
 * Nota: los datos se pierden al cerrar la app; cuando haya base de datos se guardarán ahí.
 */
object UserSession {
    // mutableStateOf hace que las pantallas se actualicen solas cuando el valor cambia
    var nombre by mutableStateOf("")
    var miembroDesde by mutableStateOf("")

    /** Guarda el nombre del usuario y, si es la primera vez, la fecha de hoy como "miembro desde". */
    fun iniciar(nombre: String) {
        this.nombre = nombre
        // La fecha solo se asigna la primera vez
        if (miembroDesde.isBlank()) {
            miembroDesde = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        }
    }

    /** Borra los datos de la sesión (se usa al cerrar sesión). */
    fun cerrar() {
        nombre = ""
        miembroDesde = ""
    }
}