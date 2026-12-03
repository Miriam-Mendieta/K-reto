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
        private set // Solo AutenticacionViewModel puede modificar este valor desde dentro

    var email by mutableStateOf("")
        private set //Evita que la vista cambie el correo sin pasar por las funciones del ViewModel

    var password by mutableStateOf("")
        private set // Mantiene el control de cambios centralizado en esta clase

    // Estados de la interfaz
    var cargando by mutableStateOf(false)
        private set // Solo el ViewModel puede activar o desactivar el estado de carga

    var mensajeError by mutableStateOf<String?>(null)
        private set

    var jugadorActual by mutableStateOf<Jugador?>(null)
        private set // Impide sobrescribir el jugador desde fuera del ViewModel

    var autenticado by mutableStateOf(false)
        private set

    // Actualizar campos desde la pantalla
    fun onNombreUsuarioChange(nuevoValor: String) {
        nombreUsuario = nuevoValor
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

    fun registrar() { //Valida los datos y registra un nuevo jugador
        if (nombreUsuario.isBlank() || email.isBlank() || password.isBlank()) {
            mensajeError = "Completa todos los campos"
            return
        }

        if (password.length < 6) {
            mensajeError = "La contraseña debe tener al menos 6 caracteres"
            return
        }

        cargando = true
        mensajeError = null

        repository.registrarJugador(
            email = email,
            password = password,
            nombreUsuario = nombreUsuario,
            onExito = { jugador ->
                cargando = false
                jugadorActual = jugador
                autenticado = true
            },
            onError = { error ->
                cargando = false
                mensajeError = error
            }
        )
    }

    fun iniciarSesion() { //se válida los datos e inicia sesión con un jugador existente
        if (email.isBlank() || password.isBlank()) {
            mensajeError = "Introduce tu correo y contraseña"
            return
        }

        cargando = true
        mensajeError = null

        repository.iniciarSesion(
            email = email,
            password = password,
            onExito = { jugador ->
                cargando = false
                jugadorActual = jugador
                autenticado = true
            },
            onError = { error ->
                cargando = false
                mensajeError = error
            }
        )
    }
    fun limpiarFormulario() { //Limpia el formulario y errores al cambiar entre Login y Registro
        nombreUsuario = ""
        email = ""
        password = ""
        mensajeError = null
        cargando = false
    }
}