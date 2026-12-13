package com.mimera.kreto.ui.screens.autenticacion

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.mimera.kreto.data.repository.JugadorRepository
import com.mimera.kreto.model.Jugador
import com.mimera.kreto.util.SeguridadEntrada

class AutenticacionViewModel(
    private val repository: JugadorRepository = JugadorRepository()
) : ViewModel() {

    companion object {
        const val MAX_INTENTOS_LOGIN = 4
    }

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

    var registroExitoso by mutableStateOf(false)
        private set

    var mensajeExitoRegistro by mutableStateOf<String?>(null)
        private set

    var intentosFallidos by mutableIntStateOf(0)
        private set

    var loginBloqueado by mutableStateOf(false)
        private set

    // Actualizar campos desde la pantalla
    fun onNombreUsuarioChange(nuevoValor: String) {
        val saneado = SeguridadEntrada.sanearNombreUsuario(nuevoValor)
        nombreUsuario = saneado
        nombreError = when {
            saneado.isBlank() -> "El nombre es obligatorio"
            saneado.trim().length < 3 -> "Mínimo 3 caracteres"
            !SeguridadEntrada.esNombreUsuarioValido(saneado) ->
                "Usa entre 3 y 20 caracteres (letras, tildes, Ñ, números, espacios, - o ')"
            else -> null
        }
        mensajeError = null
    }

    fun onEmailChange(nuevoValor: String) {
        email = SeguridadEntrada.sanearEmail(nuevoValor)
        mensajeError = null
    }

    fun onPasswordChange(nuevoValor: String) {
        password = nuevoValor
        mensajeError = null
    }

    fun onFechaNacimientoChange(nuevaFecha: String) {
        fechaNacimiento = nuevaFecha.trim()
        mensajeError = null
    }

    fun onAceptaTerminosChange(aceptado: Boolean) {
        aceptaTerminos = aceptado
        mensajeError = null
    }

    fun registrar() {
        val nombreLimpio = SeguridadEntrada.sanearNombreUsuario(nombreUsuario).trim()
        val emailLimpio = SeguridadEntrada.sanearEmail(email)
        val fechaLimpia = fechaNacimiento.trim()

        if (!SeguridadEntrada.esNombreUsuarioValido(nombreLimpio)) {
            nombreError = "Usa entre 3 y 20 caracteres (letras, tildes, Ñ, números, espacios, - o ')"
            return
        }

        if (!SeguridadEntrada.esEmailValido(emailLimpio)) {
            mensajeError = "Introduce un correo electrónico válido"
            return
        }

        if (fechaLimpia.isBlank()) {
            mensajeError = "Selecciona tu fecha de nacimiento"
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
            email = emailLimpio,
            password = password,
            nombreUsuario = nombreLimpio,
            fechaNacimiento = fechaLimpia,
            onExito = { _ ->
                repository.cerrarSesion()
                password = ""
                jugadorActual = null
                autenticado = false
                cargando = false
                mensajeError = null
                mensajeExitoRegistro = "Cuenta creada con éxito. Inicia sesión para continuar."
                registroExitoso = true
            },
            onError = { error ->
                manejarError(error)
            }
        )
    }

    fun iniciarSesion() {
        if (loginBloqueado) {
            mensajeError = "Has alcanzado el límite de $MAX_INTENTOS_LOGIN intentos fallidos."
            return
        }

        val emailLimpio = SeguridadEntrada.sanearEmail(email)
        if (emailLimpio.isBlank() || password.isBlank()) {
            mensajeError = "Datos incorrectos"
            return
        }

        iniciarCarga()

        repository.iniciarSesion(
            email = emailLimpio,
            password = password,
            onExito = { jugador ->
                intentosFallidos = 0
                loginBloqueado = false
                password = ""
                cargando = false
                jugadorActual = jugador
                autenticado = true
            },
            onError = { _ ->
                cargando = false
                intentosFallidos += 1
                if (intentosFallidos >= MAX_INTENTOS_LOGIN) {
                    loginBloqueado = true
                    mensajeError = "Datos incorrectos. Límite de $MAX_INTENTOS_LOGIN intentos alcanzado."
                } else {
                    val restantes = MAX_INTENTOS_LOGIN - intentosFallidos
                    mensajeError = "Datos incorrectos ($restantes intentos restantes)"
                }
            }
        )
    }

    fun consumirRegistroExitoso() {
        registroExitoso = false
        mensajeExitoRegistro = null
    }

    fun consumirAutenticacion() {
        autenticado = false
    }
    fun cerrarSesion() {
        repository.cerrarSesion()

        jugadorActual = null
        autenticado = false
        password = ""
    }
    fun limpiarFormulario() {
        nombreUsuario = ""
        email = ""
        password = ""
        fechaNacimiento = ""
        aceptaTerminos = false
        nombreError = null
        mensajeError = null
        mensajeExitoRegistro = null
        registroExitoso = false
        autenticado = false
        cargando = false
        intentosFallidos = 0
        loginBloqueado = false
    }

    private fun iniciarCarga() {
        cargando = true
        mensajeError = null
        nombreError = null
        mensajeExitoRegistro = null
    }

    private fun manejarError(error: String) {
        cargando = false
        mensajeError = error
    }
}