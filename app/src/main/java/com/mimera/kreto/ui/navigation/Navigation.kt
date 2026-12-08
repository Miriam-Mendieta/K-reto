package com.mimera.kreto.ui.navigation

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mimera.kreto.ui.components.KretoLayout
import com.mimera.kreto.ui.screens.autenticacion.AutenticacionViewModel
import com.mimera.kreto.ui.screens.autenticacion.LoginScreen
import com.mimera.kreto.ui.screens.autenticacion.RegistroScreen
import com.mimera.kreto.ui.screens.onboarding.OnboardingScreen
import com.mimera.kreto.ui.screens.splash.SplashScreen

@Composable
fun Navigation(
    authViewModel: AutenticacionViewModel = viewModel()
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Splash,
        enterTransition = { slideInHorizontally(initialOffsetX = { it }) },
        exitTransition = { slideOutHorizontally(targetOffsetX = { -it }) },
        popEnterTransition = { slideInHorizontally(initialOffsetX = { -it }) },
        popExitTransition = { slideOutHorizontally(targetOffsetX = { it }) }
    ) {
        composable<Routes.Splash> {
            SplashScreen(
                onTerminarSplash = {
                    navController.navigate(Routes.Onboarding) {
                        popUpTo<Routes.Splash> { inclusive = true }
                    }
                }
            )
        }

        composable<Routes.Onboarding> {
            OnboardingScreen(
                onFinalizarOnboarding = {
                    navController.navigate(Routes.Login) {
                        popUpTo<Routes.Onboarding> { inclusive = true }
                    }
                }
            )
        }

        composable<Routes.Login> {
            LoginScreen(
                viewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Routes.Home) {
                        popUpTo<Routes.Login> { inclusive = true }
                    }
                },
                onCrearPerfilClick = {
                    navController.navigate(Routes.Registro)
                }
            )
        }

        composable<Routes.Registro> {
            RegistroScreen(
                viewModel = authViewModel,
                onRegisterSuccess = {
                    navController.navigate(Routes.Login) {
                        popUpTo<Routes.Registro> { inclusive = true }
                    }
                },
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }

        composable<Routes.Home> {
            val jugador = authViewModel.jugadorActual
            KretoLayout {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 24.dp, vertical = 20.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = if (jugador != null) "¡Hola, ${jugador.nombreUsuario}!" else "Inicio K-Reto",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
    }
}