package com.mimera.kreto.util

import android.util.Patterns

object SeguridadEntrada {

    private val caracteresPeligrosos = Regex("['\";\\\\]|--|/\\*|\\*/")

    private val regexNombre = Regex(
        "^[A-Za-z0-9ÁÉÍÓÚáéíóúÑñüÜ\\-']+(?: [A-Za-z0-9ÁÉÍÓÚáéíóúÑñüÜ\\-']+)*$"
    )

    private val regexEmail = Regex(
        "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
    )

    fun contienePatronSospechoso(texto: String): Boolean {
        return caracteresPeligrosos.containsMatchIn(texto)
    }

    fun sanearNombreUsuario(nombre: String): String {
        return nombre
            .replace(caracteresPeligrosos, "")
            .replace(Regex("\\s+"), " ")
            .trimStart()
            .take(20)
    }

    fun esNombreUsuarioValido(nombre: String): Boolean {
        val limpio = nombre.trim()
        return limpio.length in 3..20 && regexNombre.matches(limpio)
    }

    fun sanearEmail(email: String): String {
        return email
            .replace(caracteresPeligrosos, "")
            .trim()
            .take(120)
    }

    fun esEmailValido(email: String): Boolean {
        val limpio = sanearEmail(email)
        return limpio.isNotEmpty() && regexEmail.matches(limpio) && Patterns.EMAIL_ADDRESS.matcher(limpio).matches()
    }
}