package com.mimera.kreto.data.remote

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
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
        return try {
            val resultado = auth.createUserWithEmailAndPassword(email.trim(), password).await()
            val user = resultado.user
            if (user != null) {
                Result.success(user)
            } else {
                Result.failure(IllegalStateException("No se pudo obtener el usuario tras el registro"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Inicia sesión en Firebase Authentication con correo y contraseña.
     */
    suspend fun iniciarSesionConEmail(email: String, password: String): Result<FirebaseUser> {
        return try {
            val resultado = auth.signInWithEmailAndPassword(email.trim(), password).await()
            val user = resultado.user
            if (user != null) {
                Result.success(user)
            } else {
                Result.failure(IllegalStateException("No se pudo obtener el usuario al iniciar sesión"))
            }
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