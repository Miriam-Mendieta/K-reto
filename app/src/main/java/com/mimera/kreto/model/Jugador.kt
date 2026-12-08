package com.mimera.kreto.model

data class Jugador(
    val id: String = "",
    val nombreUsuario: String = "",
    val email: String = "",
    val fechaNacimiento: String = "",
    val puntosXp: Int = 0,
    val nivelesDesbloqueados: List<Int> = listOf(1)
)