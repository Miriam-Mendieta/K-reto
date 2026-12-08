package com.mimera.kreto.data.remote

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.mimera.kreto.model.Jugador

class AuthFirebaseDataSource(
    private val auth: FirebaseAuth = FirebaseAuth.getInstance(),
    private val firestore: FirebaseFirestore = FirebaseFirestore.getInstance()
) {

    /**
     * Comprueba si el nombre de usuario ya existe en la colección "jugadores" de Firestore.
     */
    fun existeNombreUsuario(
        nombreUsuario: String,
        onResultado: (Boolean) -> Unit
    ) {
        val nombreLimpio = nombreUsuario.trim()
        if (nombreLimpio.isBlank()) {
            onResultado(false)
            return
        }

        firestore.collection("jugadores")
            .whereEqualTo("nombreUsuario", nombreLimpio)
            .get()
            .addOnSuccessListener { documentos ->
                onResultado(!documentos.isEmpty)
            }
            .addOnFailureListener {
                onResultado(false)
            }
    }

    /**
     * Registra un nuevo usuario en Firebase Auth y guarda su perfil inicial en Firestore
     * incluyendo fechaNacimiento, puntosXp iniciales y nivel 1 desbloqueado.
     */
    fun registrarUsuario(
        email: String,
        password: String,
        nombreUsuario: String,
        fechaNacimiento: String,
        onExito: (Jugador) -> Unit,
        onError: (String) -> Unit
    ) {
        val emailLimpio = email.trim()
        val nombreLimpio = nombreUsuario.trim()
        val fechaLimpia = fechaNacimiento.trim()

        auth.createUserWithEmailAndPassword(emailLimpio, password)
            .addOnSuccessListener { authResult ->
                val uid = authResult.user?.uid ?: auth.currentUser?.uid
                if (uid == null) {
                    onError("No se pudo obtener el usuario tras el registro")
                    return@addOnSuccessListener
                }

                val jugador = Jugador(
                    id = uid,
                    nombreUsuario = nombreLimpio,
                    email = emailLimpio,
                    fechaNacimiento = fechaLimpia,
                    puntosXp = 0,
                    nivelesDesbloqueados = listOf(1)
                )

                firestore.collection("jugadores")
                    .document(uid)
                    .set(jugador)
                    .addOnSuccessListener {
                        onExito(jugador)
                    }
                    .addOnFailureListener { error ->
                        onError(error.localizedMessage ?: "Error al guardar el perfil")
                    }
            }
            .addOnFailureListener { error ->
                onError(error.localizedMessage ?: "Error al registrar usuario")
            }
    }

    /**
     * Inicia sesión en Firebase Auth y obtiene el perfil del jugador desde Firestore.
     */
    fun iniciarSesion(
        email: String,
        password: String,
        onExito: (Jugador) -> Unit,
        onError: (String) -> Unit
    ) {
        val emailLimpio = email.trim()

        auth.signInWithEmailAndPassword(emailLimpio, password)
            .addOnSuccessListener { authResult ->
                val uid = authResult.user?.uid ?: auth.currentUser?.uid
                if (uid == null) {
                    onError("No se pudo obtener el usuario autenticado")
                    return@addOnSuccessListener
                }

                firestore.collection("jugadores")
                    .document(uid)
                    .get()
                    .addOnSuccessListener { documento ->
                        val jugador = documento.toObject(Jugador::class.java)
                            ?.copy(id = documento.id.ifBlank { uid })
                        if (jugador != null) {
                            onExito(jugador)
                        } else {
                            onError("No se encontró el perfil del jugador")
                        }
                    }
                    .addOnFailureListener { error ->
                        onError(error.localizedMessage ?: "Error al cargar el perfil")
                    }
            }
            .addOnFailureListener {
                onError("Datos incorrectos")
            }
    }

    /**
     * Comprueba si ya existe una sesión activa en el dispositivo.
     */
    fun haySesionActiva(): Boolean = auth.currentUser != null

    /**
     * Cierra la sesión actual del jugador.
     */
    fun cerrarSesion() {
        auth.signOut()
    }
}