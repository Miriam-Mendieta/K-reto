package com.mimera.kreto.data.repository


import com.mimera.kreto.data.remote.AuthFirebaseDataSource
import com.mimera.kreto.model.Jugador

class JugadorRepository(
    private val authDataSource: AuthFirebaseDataSource = AuthFirebaseDataSource()
) {

    fun registrarJugador(// Comprueba primero que el nombre de usuario no exista y luego registra al jugador
        email: String,
        password: String,
        nombreUsuario: String,
        onExito: (Jugador) -> Unit,
        onError: (String) -> Unit
    ) {
        authDataSource.existeNombreUsuario(nombreUsuario) { existe ->
            if (existe) {
                onError("El nombre de usuario '$nombreUsuario' ya está en uso")
            } else {
                authDataSource.registrarUsuario(
                    email = email,
                    password = password,
                    nombreUsuario = nombreUsuario,
                    onExito = onExito,
                    onError = onError
                )
            }
        }
    }
    fun iniciarSesion( //Inicia sesión con correo y contraseña y devuelve el perfil del jugador
        email: String,
        password: String,
        onExito: (Jugador) -> Unit,
        onError: (String) -> Unit
    ) {
        authDataSource.iniciarSesion(
            email = email,
            password = password,
            onExito = onExito,
            onError = onError
        )
    }

    fun haySesionActiva(): Boolean { //Comprueba si ya existe una sesión activa en el dispositivo
        return authDataSource.haySesionActiva()
    }
    fun cerrarSesion() {//Cierra la sesión actual del jugador
        authDataSource.cerrarSesion()
    }
}