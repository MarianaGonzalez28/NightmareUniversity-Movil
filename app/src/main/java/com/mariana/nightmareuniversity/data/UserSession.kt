package com.mariana.nightmareuniversity.data


import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import java.time.LocalDate
import java.time.format.DateTimeFormatter

object UserSession {
    var nombre by mutableStateOf("")
    var miembroDesde by mutableStateOf("")

    fun iniciar(nombre: String) {
        this.nombre = nombre
        if (miembroDesde.isBlank()) {
            miembroDesde = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
        }
    }

    fun cerrar() {
        nombre = ""
        miembroDesde = ""
    }
}