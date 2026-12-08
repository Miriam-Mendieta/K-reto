package com.mimera.kreto.data.repository

import com.mimera.kreto.data.remote.AuthFirebaseDataSource
import com.mimera.kreto.model.Jugador

class JugadorRepository(
    private val authDataSource: AuthFirebaseDataSource = AuthFirebaseDataSource()
) {

    /**
     * Comprueba primero que el nombre de usuario no exista y luego registra al jugador.
     */
    fun registrarJugador(
        email: String,
        password: String,
        nombreUsuario: String,
        onExito: (Jugador) -> Unit,
        onError: (String) -> Unit
    ) {
        val emailLimpio = email.trim()
        val nombreLimpio = nombreUsuario.trim()

        if (nombreLimpio.isBlank()) {
            onError("El nombre de usuario no puede estar vacío")
            return
        }

        authDataSource.existeNombreUsuario(nombreLimpio) { existe ->
            if (existe) {
                onError("El nombre de usuario '$nombreLimpio' ya está en uso")
            } else {
                authDataSource.registrarUsuario(
                    email = emailLimpio,
                    password = password,
                    nombreUsuario = nombreLimpio,
                    onExito = onExito,
                    onError = onError
                )
            }
        }
    }

    /**
     * Inicia sesión con correo y contraseña y devuelve el perfil del jugador.
     */
    fun iniciarSesion(
        email: String,
        password: String,
        onExito: (Jugador) -> Unit,
        onError: (String) -> Unit
    ) {
        authDataSource.iniciarSesion(
            email = email.trim(),
            password = password,
            onExito = onExito,
            onError = onError
        )
    }

    /**
     * Comprueba si ya existe una sesión activa en el dispositivo.
     */
    fun haySesionActiva(): Boolean = authDataSource.haySesionActiva()

    /**
     * Cierra la sesión actual del jugador.
     */
    fun cerrarSesion() {
        authDataSource.cerrarSesion()
    }
}