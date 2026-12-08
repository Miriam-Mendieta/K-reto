package com.mimera.kreto.data.repository

import com.mimera.kreto.data.remote.AuthFirebaseDataSource
import com.mimera.kreto.model.Jugador
import com.mimera.kreto.util.SeguridadEntrada

class JugadorRepository(
    private val authDataSource: AuthFirebaseDataSource = AuthFirebaseDataSource()
) {

    /**
     * Sanea y valida los datos de registro, comprueba la disponibilidad del nombre de usuario
     * y registra al jugador incluyendo su fecha de nacimiento en Firestore.
     */
    fun registrarJugador(
        email: String,
        password: String,
        nombreUsuario: String,
        fechaNacimiento: String,
        onExito: (Jugador) -> Unit,
        onError: (String) -> Unit
    ) {
        val emailLimpio = SeguridadEntrada.sanearEmail(email)
        val nombreLimpio = SeguridadEntrada.sanearNombreUsuario(nombreUsuario).trim()
        val fechaLimpia = fechaNacimiento.trim()

        if (!SeguridadEntrada.esNombreUsuarioValido(nombreLimpio)) {
            onError("Usa entre 3 y 20 caracteres (letras, tildes, Ñ, números, espacios, - o ')")
            return
        }

        if (!SeguridadEntrada.esEmailValido(emailLimpio)) {
            onError("Introduce un correo electrónico válido")
            return
        }

        if (fechaLimpia.isBlank()) {
            onError("Selecciona tu fecha de nacimiento")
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
                    fechaNacimiento = fechaLimpia,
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
        val emailLimpio = SeguridadEntrada.sanearEmail(email)
        authDataSource.iniciarSesion(
            email = emailLimpio,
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