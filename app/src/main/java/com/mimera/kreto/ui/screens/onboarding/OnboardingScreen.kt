package com.mimera.kreto.ui.screens.onboarding


import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.mimera.Kreto_App.R
import com.mimera.kreto.ui.navigation.Routes
import com.mimera.kreto.ui.theme.KretoTheme
import kotlinx.coroutines.launch

/**
 * Representa cada paso de la introducción de K-Reto.
 */
data class PasoOnboarding(
    val titulo: String,
    val descripcion: String,
    val icono: ImageVector
)

/**
 * Pantalla de onboarding de K-Reto.
 */
@Composable
fun OnboardingScreen(navController: NavController) {
    OnboardingContenido(
        onFinalizar = {
            navController.navigate(Routes.Login) {
                popUpTo<Routes.Onboarding> { inclusive = true }
            }
        }
    )
}

/**
 * Contenido visual del onboarding
 */
@Composable
fun OnboardingContenido(
    onFinalizar: () -> Unit
) {
    val pasos = listOf(
        PasoOnboarding(
            titulo = stringResource(R.string.Aprende),
            descripcion = stringResource(R.string.descripcio_resuelve),
            icono = Icons.Default.DateRange
        ),
        PasoOnboarding(
            titulo = stringResource(R.string.titulo_supera),
            descripcion = stringResource(R.string.descripcion_prueba),
            icono = Icons.Default.Edit
        ),
        PasoOnboarding(
            titulo = stringResource(R.string.titulo_listo),
            descripcion = stringResource(R.string.descripcion_listo),
            icono = Icons.Default.CheckCircle
        )
    )

    val pagerState = rememberPagerState(initialPage = 0) { pasos.size }
    val scope = rememberCoroutineScope()
    val esUltimaPagina = pagerState.currentPage == pasos.lastIndex

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        // Área principal con las páginas deslizables
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) { pagina ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    imageVector = pasos[pagina].icono,
                    contentDescription = null,
                    modifier = Modifier.size(88.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = pasos[pagina].titulo,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = pasos[pagina].descripcion,
                    fontSize = 15.sp,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        }

        // Barra inferior de navegación
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (!esUltimaPagina) {
                TextButton(onClick = onFinalizar) {
                    Text(stringResource(R.string.saltar))
                }

                Button(onClick = {
                    scope.launch {
                        pagerState.animateScrollToPage(pagerState.currentPage + 1)
                    }
                }) {
                    Text(stringResource(R.string.siguiente))
                }
            } else {
                Button(
                    onClick = onFinalizar,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(stringResource(R.string.empezar))
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OnboardingPreview() {
    KretoTheme(darkTheme = true) {
        OnboardingContenido(onFinalizar = {})
    }
}