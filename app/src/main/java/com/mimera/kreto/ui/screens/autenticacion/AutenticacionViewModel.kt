package com.mimera.kreto.ui.screens.autenticacion

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.mimera.kreto.data.repository.JugadorRepository
import com.mimera.kreto.model.Jugador

class AutenticacionViewModel(
    private val repository: JugadorRepository = JugadorRepository()
) : ViewModel() {

    // Campos del formulario
    var nombreUsuario by mutableStateOf("")
        private set

    var email by mutableStateOf("")
        private set

    var password by mutableStateOf("")
        private set

    var fechaNacimiento by mutableStateOf("")
        private set

    var aceptaTerminos by mutableStateOf(false)
        private set

    // Estados de validación y de la interfaz
    var nombreError by mutableStateOf<String?>(null)
        private set

    var cargando by mutableStateOf(false)
        private set

    var mensajeError by mutableStateOf<String?>(null)
        private set

    var jugadorActual by mutableStateOf<Jugador?>(null)
        private set

    var autenticado by mutableStateOf(false)
        private set

    // Actualizar campos desde la pantalla
    fun onNombreUsuarioChange(nuevoValor: String) {
        nombreUsuario = nuevoValor
        nombreError = if (nuevoValor.isBlank()) "El nombre es obligatorio" else null
        mensajeError = null
    }

    fun onEmailChange(nuevoValor: String) {
        email = nuevoValor
        mensajeError = null
    }

    fun onPasswordChange(nuevoValor: String) {
        password = nuevoValor
        mensajeError = null
    }

    fun onFechaNacimientoChange(nuevaFecha: String) {
        fechaNacimiento = nuevaFecha
        mensajeError = null
    }

    fun onAceptaTerminosChange(aceptado: Boolean) {
        aceptaTerminos = aceptado
        mensajeError = null
    }

    fun registrar() {
        if (nombreUsuario.isBlank()) {
            nombreError = "El nombre es obligatorio"
            return
        }

        if (email.isBlank() || password.isBlank()) {
            mensajeError = "Completa todos los campos"
            return
        }

        if (password.length < 6) {
            mensajeError = "La contraseña debe tener al menos 6 caracteres"
            return
        }

        if (!aceptaTerminos) {
            mensajeError = "Debes aceptar los términos y la política de privacidad"
            return
        }

        iniciarCarga()

        repository.registrarJugador(
            email = email,
            password = password,
            nombreUsuario = nombreUsuario,
            onExito = ::manejarExito,
            onError = ::manejarError
        )
    }

    fun iniciarSesion() {
        if (email.isBlank() || password.isBlank()) {
            mensajeError = "Introduce tu correo y contraseña"
            return
        }

        iniciarCarga()

        repository.iniciarSesion(
            email = email,
            password = password,
            onExito = ::manejarExito,
            onError = ::manejarError
        )
    }

    fun consumirAutenticacion() {
        autenticado = false
    }

    fun limpiarFormulario() {
        nombreUsuario = ""
        email = ""
        password = ""
        fechaNacimiento = ""
        aceptaTerminos = false
        nombreError = null
        mensajeError = null
        autenticado = false
        cargando = false
    }

    private fun iniciarCarga() {
        cargando = true
        mensajeError = null
        nombreError = null
    }

    private fun manejarExito(jugador: Jugador) {
        cargando = false
        jugadorActual = jugador
        autenticado = true
    }

    private fun manejarError(error: String) {
        cargando = false
        mensajeError = error
    }
}