package com.mimera.kreto.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mimera.Kreto_App.R
import com.mimera.kreto.ui.theme.KretoTheme

/**
 * Layout base reutilizable de toda la aplicación.
 *
 * Incluye:
 * - TopBar con logo y botón de volver opcional.
 * - Contenido principal.
 * - Pie de página con lema opcional.
 */
@Composable
fun KretoLayout(
    modifier: Modifier = Modifier,
    lemaPie: String = stringResource(R.string.lema_inferior),// Texto mostrado en el pie de página
    mostrarPie: Boolean = true, // Permite mostrar u ocultar el pie de pantalla
    onVolverClick: (() -> Unit)? = null,// Callback del botón volver. Si es null no se mostrará el icono.
    accionesTopBar: @Composable RowScope.() -> Unit = {},// Acciones personalizadas que aparecerán en la parte derecha de la TopBar
    content: @Composable (PaddingValues) -> Unit // Contenido principal de la pantalla
) {
    val colorScheme = MaterialTheme.colorScheme

    Scaffold(
        modifier = modifier.fillMaxSize(),
        containerColor = colorScheme.background,// Color de fondo principal
        topBar = {// Cabecera de la pantalla
            KretoTopBarLogo(
                onVolverClick = onVolverClick,
                acciones = accionesTopBar
            )
        },
        bottomBar = {// Pie de página opcional
            if (mostrarPie) {
                KretoPieLema(lema = lemaPie)
            }
        }
    ) { innerPadding ->
        Box( // Contenedor para el contenido de la pantalla
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            content(PaddingValues(0.dp))
        }
    }
}

/**
 * TopBar personalizada de K-Reto.
 *
 * Muestra:
 * - Botón volver opcional.
 * - Logo de la aplicación.
 * - Acciones adicionales configurables.
 */
@Composable
private fun KretoTopBarLogo(
    onVolverClick: (() -> Unit)?,
    acciones: @Composable RowScope.() -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme

    Surface(
        color = colorScheme.surface,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp)
            ) {
                if (onVolverClick != null) {
                    IconButton(
                        onClick = onVolverClick,
                        modifier = Modifier.align(Alignment.CenterStart)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = "Volver",
                            tint = colorScheme.onSurface
                        )
                    }
                }

                Image(// Logo de la aplicación
                    painter = painterResource(id = R.drawable.logokreto),
                    contentDescription = "Logo K-reto",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .height(50.dp)
                        .align(Alignment.Center)
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.align(Alignment.CenterEnd)
                ) {
                    acciones()
                }
            }
            // Línea separadora inferior
            HorizontalDivider(color = colorScheme.outlineVariant, thickness = 1.dp)
        }
    }
}
/**
 * Pie de página que muestra el eslogan de la aplicación.
 */
@Composable
private fun KretoPieLema(lema: String) {
    val colorScheme = MaterialTheme.colorScheme

    Surface(
        color = colorScheme.background,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.fillMaxWidth()) {
            HorizontalDivider(color = colorScheme.outlineVariant, thickness = 1.dp)
            Text(
                text = lema,
                color = colorScheme.onBackground.copy(alpha = 0.85f),
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 1.5.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun KretoLayoutPreview() {
    KretoTheme(darkTheme = true) {
        KretoLayout(
            lemaPie = stringResource(R.string.lema_inferior),
            onVolverClick = {}
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
                Text(
                    text = "Contenido de la pantalla",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Cuerpo reutilizable conectado a KretoTheme.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}