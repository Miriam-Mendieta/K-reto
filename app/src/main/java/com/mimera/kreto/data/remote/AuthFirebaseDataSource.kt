package com.mimera.kreto.data.remote


import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.mimera.kreto.model.Jugador

class AuthFirebaseDataSource {
    private val auth = FirebaseAuth.getInstance() // Instancia de Firebase Authentication
    private val firestore = FirebaseFirestore.getInstance() //Instancia de Firestore
    fun existeNombreUsuario(  // Comprobar si el nombre de usuario ya existe en Firestore
        nombreUsuario: String,
        onResultado: (Boolean) -> Unit
    ) {
        firestore.collection("jugadores")
            .whereEqualTo("nombreUsuario", nombreUsuario.trim())
            .get()
            .addOnSuccessListener { documentos ->
                onResultado(!documentos.isEmpty)
            }
            .addOnFailureListener {
                onResultado(false)
            }
    }

    fun registrarUsuario( // Registrar un nuevo usuario en Auth y guardarlo en Firestore
        email: String,
        password: String,
        nombreUsuario: String,
        onExito: (Jugador) -> Unit,
        onError: (String) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email.trim(), password)
            .addOnSuccessListener {
                val firebaseUser = auth.currentUser

                if (firebaseUser != null) {
                    val jugador = Jugador(
                        id = firebaseUser.uid,
                        nombreUsuario = nombreUsuario.trim(),
                        email = email.trim()
                    )

                    firestore.collection("jugadores")
                        .document(firebaseUser.uid)
                        .set(jugador)
                        .addOnSuccessListener {
                            onExito(jugador)
                        }
                        .addOnFailureListener { error ->
                            onError(error.message ?: "Error al guardar el perfil")
                        }
                }
            }
            .addOnFailureListener { error ->
                onError(error.message ?: "Error al registrar usuario")
            }
    }

    fun iniciarSesion( //Iniciar sesión y traer los datos del jugador desde Firestore
        email: String,
        password: String,
        onExito: (Jugador) -> Unit,
        onError: (String) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email.trim(), password)
            .addOnSuccessListener {
                val uid = auth.currentUser?.uid

                if (uid != null) {
                    firestore.collection("jugadores")
                        .document(uid)
                        .get()
                        .addOnSuccessListener { documento ->
                            val jugador = documento.toObject(Jugador::class.java)
                            if (jugador != null) {
                                onExito(jugador)
                            } else {
                                onError("No se encontró el perfil del jugador")
                            }
                        }
                        .addOnFailureListener { error ->
                            onError(error.message ?: "Error al cargar el perfil")
                        }
                }
            }
            .addOnFailureListener { error ->
                onError(error.message ?: "Correo o contraseña incorrectos")
            }
    }

    fun haySesionActiva(): Boolean { //Saber si hay alguien con sesión iniciada (splash)
        return auth.currentUser != null
    }

    fun cerrarSesion() { //Cerrar sesión
        auth.signOut()
    }
}