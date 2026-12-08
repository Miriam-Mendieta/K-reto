package com.mimera.kreto.data.remote

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.tasks.await

/**
 * Servicio encargado de encapsular las operaciones de Firebase Authentication
 * para la aplicación K-Reto.
 */
class FirebaseAuthService(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance()
) {

    /**
     * Devuelve el usuario actualmente autenticado en Firebase Auth, o null si no hay sesión activa.
     */
    fun usuarioActual(): FirebaseUser? = auth.currentUser

    /**
     * Devuelve el UID del usuario autenticado, útil como clave primaria en Firestore.
     */
    fun obtenerUidActual(): String? = auth.currentUser?.uid

    /**
     * Registra un nuevo usuario en Firebase Authentication con correo y contraseña.
     */
    suspend fun registrarConEmail(email: String, password: String): Result<FirebaseUser> {
        val emailLimpio = email.trim()
        if (emailLimpio.isBlank() || password.isEmpty()) {
            return Result.failure(IllegalArgumentException("Correo o contraseña no válidos"))
        }

        return try {
            val resultado = auth.createUserWithEmailAndPassword(emailLimpio, password).await()
            val user = resultado.user
            if (user != null) {
                Result.success(user)
            } else {
                Result.failure(IllegalStateException("No se pudo obtener el usuario tras el registro"))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Inicia sesión en Firebase Authentication con correo y contraseña.
     */
    suspend fun iniciarSesionConEmail(email: String, password: String): Result<FirebaseUser> {
        val emailLimpio = email.trim()
        if (emailLimpio.isBlank() || password.isEmpty()) {
            return Result.failure(IllegalArgumentException("Datos incorrectos"))
        }

        return try {
            val resultado = auth.signInWithEmailAndPassword(emailLimpio, password).await()
            val user = resultado.user
            if (user != null) {
                Result.success(user)
            } else {
                Result.failure(IllegalStateException("No se pudo obtener el usuario al iniciar sesión"))
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Cierra la sesión activa en Firebase Authentication.
     */
    fun cerrarSesion() {
        auth.signOut()
    }
}