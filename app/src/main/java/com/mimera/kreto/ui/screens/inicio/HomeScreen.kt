package com.mimera.kreto.ui.screens.inicio

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mimera.kreto.R
import com.mimera.kreto.model.Jugador
import com.mimera.kreto.model.Nivel
import com.mimera.kreto.ui.components.KretoLayout
import com.mimera.kreto.ui.theme.KretoTheme

@Composable
fun HomeScreen(
    jugadorActual: Jugador?,
    onRankingClick: () -> Unit = {},
    onNivelClick: (Int) -> Unit = {},
    onConfiguracionClick: () -> Unit = {},
    onCerrarSesionClick: () -> Unit
) {
    LaunchedEffect(jugadorActual) {
        if (jugadorActual == null) {
            onCerrarSesionClick()
        }
    }

    jugadorActual?.let { jugador ->
        HomeContenido(
            jugador = jugador,
            onRankingClick = onRankingClick,
            onNivelClick = onNivelClick,
            onConfiguracionClick = onConfiguracionClick,
            onCerrarSesionClick = onCerrarSesionClick
        )
    }
}

@Composable
fun HomeContenido(
    jugador: Jugador,
    onRankingClick: () -> Unit,
    onNivelClick: (Int) -> Unit,
    onConfiguracionClick: () -> Unit,
    onCerrarSesionClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colorScheme = MaterialTheme.colorScheme
    val nombreSaludo = jugador.nombreUsuario.trim().ifBlank { stringResource(R.string.home_usuario_defecto) }

    val niveles = listOf(
        Nivel(
            numero = 1,
            codigo = "01",
            titulo = stringResource(R.string.home_nivel01),
            subtitulo = stringResource(R.string.home_nivel01_desc),
            metaXp = 100,
            textoDesbloqueado = stringResource(R.string.home_jugar_retos)
        ),
        Nivel(
            numero = 2,
            codigo = "02",
            titulo = stringResource(R.string.home_nivel02),
            subtitulo = stringResource(R.string.home_nivel02_desc),
            metaXp = 100,
            textoDesbloqueado = stringResource(R.string.home_jugar_retos)
        ),
        Nivel(
            numero = 3,
            codigo = "03",
            titulo = stringResource(R.string.home_nivel03),
            subtitulo = stringResource(R.string.home_nivel03_desc),
            metaXp = 200,
            textoDesbloqueado = stringResource(R.string.home_jugar_retos)
        )
    )

    val siguienteMeta = when {
        jugador.puntosXp < 100 -> 100
        jugador.puntosXp < 200 -> 200
        else -> ((jugador.puntosXp / 100) + 1) * 100
    }
    val progresoMeta = (jugador.puntosXp.toFloat() / siguienteMeta.toFloat()).coerceIn(0f, 1f)

    KretoLayout(
        modifier = modifier,
        lemaPie = stringResource(R.string.lema_inferior),
        onVolverClick = null,
        accionesTopBar = {
            IconButton(onClick = onConfiguracionClick) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = stringResource(R.string.home_configuracion),
                    tint = colorScheme.onSurface
                )
            }
            IconButton(onClick = onCerrarSesionClick) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                    contentDescription = stringResource(R.string.home_salir),
                    tint = colorScheme.onSurface
                )
            }
        }
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Tarjeta de saludo al jugador actual, meta y XP
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = colorScheme.surface),
                    border = BorderStroke(1.dp, colorScheme.outlineVariant)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = stringResource(
                                        R.string.home_saludo,
                                        nombreSaludo
                                    ),
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = colorScheme.onSurface
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = stringResource(
                                        R.string.home_proxima_meta,
                                        siguienteMeta
                                    ),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = colorScheme.onSurfaceVariant
                                )
                            }

                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = "${jugador.puntosXp}",
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = colorScheme.primary
                                )
                                Text(
                                    text = stringResource(R.string.home_puntos),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        LinearProgressIndicator(
                            progress = { progresoMeta },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(99.dp)),
                            color = colorScheme.primary,
                            trackColor = colorScheme.surfaceVariant
                        )
                    }
                }
            }

            // Acceso a Ranking Top 10
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = onRankingClick,
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = colorScheme.secondaryContainer,
                        contentColor = colorScheme.onSecondaryContainer
                    ),
                    border = BorderStroke(1.dp, colorScheme.secondary.copy(alpha = 0.45f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.EmojiEvents,
                                contentDescription = stringResource(R.string.home_ranking_desc),
                                tint = colorScheme.secondary
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Text(
                                text = stringResource(R.string.home_ranking_top10),
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Medium,
                                color = colorScheme.onSecondaryContainer
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = colorScheme.secondary
                        )
                    }
                }
            }

            // Más aire entre el botón/tarjeta de Ranking y el título centrado de niveles
            item {
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    text = stringResource(R.string.home_elige_nivel),
                    style = MaterialTheme.typography.labelLarge,
                    fontWeight = FontWeight.SemiBold,
                    color = colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            // Listado de niveles
            items(niveles, key = { it.numero }) { nivel ->
                val desbloqueado = nivel.numero in jugador.nivelesDesbloqueados

                Card(
                    modifier = Modifier.fillMaxWidth(),
                    onClick = { if (desbloqueado) onNivelClick(nivel.numero) },
                    enabled = desbloqueado,
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (desbloqueado) {
                            colorScheme.primaryContainer
                        } else {
                            colorScheme.surface
                        },
                        contentColor = if (desbloqueado) {
                            colorScheme.onPrimaryContainer
                        } else {
                            colorScheme.onSurface
                        },
                        disabledContainerColor = colorScheme.surface.copy(alpha = 0.85f),
                        disabledContentColor = colorScheme.onSurfaceVariant
                    ),
                    border = BorderStroke(
                        width = if (desbloqueado) 1.5.dp else 1.dp,
                        color = if (desbloqueado) {
                            colorScheme.primary
                        } else {
                            colorScheme.outlineVariant
                        }
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.weight(1f)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(
                                            if (desbloqueado) {
                                                colorScheme.primary
                                            } else {
                                                colorScheme.surfaceVariant
                                            }
                                        ),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = nivel.codigo,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        fontFamily = FontFamily.Monospace,
                                        color = if (desbloqueado) {
                                            colorScheme.onPrimary
                                        } else {
                                            colorScheme.onSurfaceVariant
                                        }
                                    )
                                }

                                Spacer(modifier = Modifier.width(12.dp))

                                Column {
                                    Text(
                                        text = nivel.titulo,
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = if (desbloqueado) {
                                            colorScheme.onPrimaryContainer
                                        } else {
                                            colorScheme.onSurface
                                        }
                                    )
                                    Text(
                                        text = nivel.subtitulo,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = if (desbloqueado) {
                                            colorScheme.onPrimaryContainer.copy(alpha = 0.85f)
                                        } else {
                                            colorScheme.onSurfaceVariant
                                        }
                                    )
                                }
                            }

                            if (desbloqueado) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                    contentDescription = stringResource(R.string.home_entrar_nivel),
                                    tint = colorScheme.primary
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.Default.Lock,
                                    contentDescription = stringResource(R.string.home_nivel_bloqueado_desc),
                                    tint = colorScheme.onSurfaceVariant
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = if (desbloqueado) {
                                nivel.textoDesbloqueado
                            } else {
                                stringResource(
                                    R.string.home_nivel_bloqueado,
                                    nivel.metaXp
                                )
                            },
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = if (desbloqueado) FontWeight.Medium else FontWeight.Normal,
                            color = if (desbloqueado) {
                                colorScheme.onPrimaryContainer
                            } else {
                                colorScheme.onSurfaceVariant
                            }
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun HomePreview() {
    KretoTheme(darkTheme = true, dynamicColor = false) {
        HomeContenido(
            jugador = Jugador(
                id = "4awHPAdataakQ5PLKAV9BV1oUeg1",
                nombreUsuario = "miriam",
                email = "miriam@gmail.com",
                fechaNacimiento = "10/05/2000",
                puntosXp = 65,
                nivelesDesbloqueados = listOf(1)
            ),
            onRankingClick = {},
            onNivelClick = {},
            onConfiguracionClick = {},
            onCerrarSesionClick = {}
        )
    }
}