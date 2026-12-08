package com.mimera.kreto.model

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class NivelTest {

    private val nivelBasico = Nivel(
        numero = 1,
        codigo = "01",
        titulo = "Básico",
        subtitulo = "Variables, tipos y operadores",
        metaXp = 100,
        textoDesbloqueado = "Jugar · 10 retos"
    )

    private val nivelIntermedio = Nivel(
        numero = 2,
        codigo = "02",
        titulo = "Intermedio",
        subtitulo = "Funciones y colecciones",
        metaXp = 100,
        textoDesbloqueado = "Jugar · 10 retos"
    )

    @Test
    fun jugadorNuevoTieneSoloNivelUnoDesbloqueado() {
        val jugador = Jugador(
            id = "uid_1",
            nombreUsuario = "miriam",
            email = "miriam@gmail.com",
            puntosXp = 0,
            nivelesDesbloqueados = listOf(1)
        )

        assertTrue(nivelBasico.numero in jugador.nivelesDesbloqueados)
        assertFalse(nivelIntermedio.numero in jugador.nivelesDesbloqueados)
        assertEquals("01", nivelBasico.codigo)
    }

    @Test
    fun jugadorConDosNivelesDesbloqueadosPuedeEntrarAIntermedio() {
        val jugador = Jugador(
            id = "uid_2",
            nombreUsuario = "miriam",
            email = "miriam@gmail.com",
            puntosXp = 120,
            nivelesDesbloqueados = listOf(1, 2)
        )

        assertTrue(nivelBasico.numero in jugador.nivelesDesbloqueados)
        assertTrue(nivelIntermedio.numero in jugador.nivelesDesbloqueados)
    }
}