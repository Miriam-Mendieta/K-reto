package com.mimera.kreto.auth

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AutenticacionReglasTest {
    private data class ResultadoIntento(
        val intentos: Int,
        val mensaje: String?
    )
    private fun normalizarUsuario(entrada: String): String = entrada.trim()

    private fun evaluarIntentoFallido(intentosPrevios: Int): ResultadoIntento {
        val nuevosIntentos = intentosPrevios + 1
        return if (nuevosIntentos >= 4) {
            ResultadoIntento(
                intentos = nuevosIntentos,
                mensaje = "Has superado el límite de 4 intentos fallidos"
            )
        } else {
            ResultadoIntento(
                intentos = nuevosIntentos,
                mensaje = "Datos incorrectos"
            )
        }
    }
    @Test
    fun primerosTresIntentosFallidosDevuelvenDatosIncorrectosSinBloquear() {
        var intentos = 0
        var mensaje: String? = null
        repeat(3) {
            val resultado = evaluarIntentoFallido(intentos)
            intentos = resultado.intentos
            mensaje = resultado.mensaje
        }
        assertEquals(3, intentos)
        assertEquals("Datos incorrectos", mensaje)
        assertFalse(intentos >= 4)
    }
    @Test
    fun cuartoIntentoFallidoActivaBloqueo() {
        val resultado = evaluarIntentoFallido(intentosPrevios = 3)

        assertEquals(4, resultado.intentos)
        assertTrue(resultado.intentos >= 4)
        assertEquals("Has superado el límite de 4 intentos fallidos", resultado.mensaje)
    }
    @Test
    fun normalizarUsuarioEliminaEspaciosExtremos() {
        assertEquals("miriam", normalizarUsuario("  miriam  "))
        assertEquals("koder_01", normalizarUsuario("\tkoder_01\n"))
        assertEquals("", normalizarUsuario("   "))
    }
}