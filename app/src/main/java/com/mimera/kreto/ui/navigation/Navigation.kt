package com.mimera.kreto.ui.navigation

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.kreto.app.ui.screens.onboarding.OnboardingScreen
import com.mimera.kreto.ui.screens.autenticacion.AutenticacionViewModel
import com.mimera.kreto.ui.screens.autenticacion.LoginScreen
import com.mimera.kreto.ui.screens.autenticacion.RegistroScreen
import com.mimera.kreto.ui.screens.onboarding.OnboardingScreen
import com.mimera.kreto.ui.screens.splash.SplashScreen

/**
 * Componente Composable que gestiona el grafo de navegación de K-Reto.
 * Configura las pantallas disponibles, las animaciones de transición y la comunicación entre ellas.
 */
@Composable
fun Navigation() {
    // Crea y conserva el controlador encargado de gestionar el historial de pantallas
    val navController = rememberNavController()

    // Instancia única de AutenticacionViewModel compartida entre Login y Registro
    val authViewModel: AutenticacionViewModel = viewModel()

    // NavHost conecta el NavController con todos los destinos definidos en Routes
    NavHost(
        navController = navController,
        startDestination = Routes.Splash,
        enterTransition = { slideInHorizontally(initialOffsetX = { it }) },
        exitTransition = { slideOutHorizontally(targetOffsetX = { -it }) },
        popEnterTransition = { slideInHorizontally(initialOffsetX = { -it }) },
        popExitTransition = { slideOutHorizontally(targetOffsetX = { it }) }
    ) {
        // Pantalla de Bienvenida (SplashScreen)
        composable<Routes.Splash> {
            SplashScreen(
                onTerminarSplash = {
                    navController.navigate(Routes.Onboarding) {
                        popUpTo<Routes.Splash> { inclusive = true }
                    }
                }
            )
        }

        // Pantalla de Introducción (OnboardingScreen)
        composable<Routes.Onboarding> {
            OnboardingScreen(
                onFinalizarOnboarding = {
                    navController.navigate(Routes.Login) {
                        popUpTo<Routes.Onboarding> { inclusive = true }
                    }
                }
            )
        }

        // Pantalla de Inicio de Sesión (LoginScreen)
        composable<Routes.Login> {
            LoginScreen(
                viewModel = authViewModel,
                onLoginSuccess = {
                    navController.navigate(Routes.Home) {
                        popUpTo<Routes.Login> { inclusive = true }
                    }
                },
                onNavigateToRegister = {
                    navController.navigate(Routes.Registro)
                }
            )
        }

        // Pantalla de Registro (RegistroScreen)
        composable<Routes.Registro> {
            RegistroScreen(
                viewModel = authViewModel,
                onRegisterSuccess = {
                    navController.navigate(Routes.Home) {
                        popUpTo<Routes.Login> { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }

        // Destino principal tras autenticarse
        composable<Routes.Home> {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Inicio K-Reto",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }
    }
}