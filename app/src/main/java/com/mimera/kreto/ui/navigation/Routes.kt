package com.mimera.kreto.ui.navigation

import kotlinx.serialization.Serializable


/**
 * Clase sellada (sealed class) que representa todas las rutas o pantallas disponibles en la app.
 * La anotación @Serializable permite usar el sistema de navegación tipo seguro (Type-Safe Navigation).
 */
sealed class Routes {

    // Ruta inicial de bienvenida con verificación de sesión
    @Serializable
    object Splash : Routes()

    // Ruta de introducción previa al acceso del jugador
    @Serializable
    object Onboarding : Routes()

    // Ruta para iniciar sesión con correo y contraseña
    @Serializable
    object Login : Routes()

    // Ruta para crear una nueva cuenta de jugador
    @Serializable
    object Registro : Routes()

    // Ruta de la pantalla principal de K-Reto tras autenticarse
    @Serializable
    object Home : Routes()
}
