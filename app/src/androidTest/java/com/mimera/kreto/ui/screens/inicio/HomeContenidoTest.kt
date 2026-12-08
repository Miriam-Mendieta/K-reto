package com.mimera.kreto.ui.screens.inicio

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.v2.createComposeRule
import androidx.compose.ui.test.onAllNodesWithContentDescription
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import com.mimera.kreto.model.Jugador
import com.mimera.kreto.ui.theme.KretoTheme
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test

class HomeContenidoTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    private val jugadorBasico = Jugador(
        id = "uid_test_1",
        nombreUsuario = "miriam",
        email = "miriam@gmail.com",
        fechaNacimiento = "10/05/2000",
        puntosXp = 40,
        nivelesDesbloqueados = listOf(1)
    )

    @Test
    fun muestraSaludoTituloYEstadosDeNiveles() {
        composeTestRule.setContent {
            KretoTheme(darkTheme = true, dynamicColor = false) {
                HomeContenido(
                    jugador = jugadorBasico,
                    onRankingClick = {},
                    onNivelClick = {},
                    onConfiguracionClick = {},
                    onCerrarSesionClick = {}
                )
            }
        }

        composeTestRule.waitForIdle()

        composeTestRule.onNodeWithText("¡Hola, miriam!").assertIsDisplayed()
        composeTestRule.onNodeWithText("Ranking Top 10").assertIsDisplayed()
        composeTestRule.onNodeWithText("ELIGE TU NIVEL").assertIsDisplayed()

        composeTestRule.onNodeWithContentDescription("Entrar al nivel").assertIsEnabled()

        val candados = composeTestRule.onAllNodesWithContentDescription("Nivel bloqueado")
        candados[0].assertIsNotEnabled()
        candados[1].assertIsNotEnabled()
    }

    @Test
    fun pulsarSalirEnTopBarDisparaOnCerrarSesionClick() {
        var cerrarSesionInvocado = false

        composeTestRule.setContent {
            KretoTheme(darkTheme = true, dynamicColor = false) {
                HomeContenido(
                    jugador = jugadorBasico,
                    onRankingClick = {},
                    onNivelClick = {},
                    onConfiguracionClick = {},
                    onCerrarSesionClick = { cerrarSesionInvocado = true }
                )
            }
        }

        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithContentDescription("Salir").performClick()
        assertTrue(cerrarSesionInvocado)
    }
}