package com.mimera.kreto.ui.navigation

import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mimera.kreto.ui.screens.autenticacion.AutenticacionViewModel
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
        startDestination = Routes.Splash, // Pantalla inicial al abrir la app
        // Transiciones animadas horizontales al deslizar entre pantallas
        enterTransition = { slideInHorizontally(initialOffsetX = { it }) },
        exitTransition = { slideOutHorizontally(targetOffsetX = { -it }) },
        popEnterTransition = { slideInHorizontally(initialOffsetX = { -it }) },
        popExitTransition = { slideOutHorizontally(targetOffsetX = { it }) }
    ) {
        // Pantalla de Bienvenida (SplashScreen)
        composable<Routes.Splash> {
            SplashScreen(
                onTerminarSplash = {
                    // Avanza al Onboarding y elimina Splash del historial para no volver atrás
                    navController.navigate(Routes.Onboarding) {
                        popUpTo<Routes.Splash> { inclusive = true }
                    }
                }
            )
        }

// Pantalla de Introducción (OnboardingScreen)
        composable<Routes.Onboarding> {
            OnboardingScreen(navController = navController)
        }
    }
}




