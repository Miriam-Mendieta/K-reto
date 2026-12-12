package com.mimera.kreto.ui.screens.onboarding

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Code
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mimera.Kreto_App.R
import com.mimera.kreto.ui.components.KretoLayout
import com.mimera.kreto.ui.theme.KretoTheme
import kotlinx.coroutines.launch

data class PasoOnboarding(
    @StringRes val tituloRes: Int,
    @StringRes val descripcionRes: Int,
    val icono: ImageVector
)

private val pasosPorDefecto = listOf(
    PasoOnboarding(
        tituloRes = R.string.onboarding_title_1,
        descripcionRes = R.string.onboarding_desc_1,
        icono = Icons.Rounded.School
    ),
    PasoOnboarding(
        tituloRes = R.string.onboarding_title_2,
        descripcionRes = R.string.onboarding_desc_2,
        icono = Icons.Rounded.Code
    ),
    PasoOnboarding(
        tituloRes = R.string.onboarding_title_3,
        descripcionRes = R.string.onboarding_desc_3,
        icono = Icons.Rounded.EmojiEvents
    )
)

@Composable
fun OnboardingScreen(
    onFinalizarOnboarding: () -> Unit,
    modifier: Modifier = Modifier
) {
    OnboardingContenido(
        pasos = pasosPorDefecto,
        onComenzarClick = onFinalizarOnboarding,
        modifier = modifier
    )
}

@Composable
fun OnboardingContenido(
    pasos: List<PasoOnboarding>,
    onComenzarClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val pagerState = rememberPagerState(pageCount = { pasos.size })
    val coroutineScope = rememberCoroutineScope()
    val esUltimaPagina = pagerState.currentPage == pasos.lastIndex

    KretoLayout(
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                if (!esUltimaPagina) {
                    TextButton(onClick = onComenzarClick) {
                        Text(text = stringResource(R.string.onboarding_skip))
                    }
                }
            }

            HorizontalPager(
                state = pagerState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) { page ->
                val paso = pasos[page]
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        imageVector = paso.icono,
                        contentDescription = stringResource(paso.tituloRes),
                        modifier = Modifier.size(88.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )

                    Spacer(modifier = Modifier.height(28.dp))

                    Text(
                        text = stringResource(paso.tituloRes),
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = TextAlign.Center
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = stringResource(paso.descripcionRes),
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                repeat(pasos.size) { index ->
                    val activo = index == pagerState.currentPage
                    Box(
                        modifier = Modifier
                            .size(if (activo) 10.dp else 8.dp)
                            .clip(CircleShape)
                            .background(
                                if (activo) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                            )
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (esUltimaPagina) {
                        onComenzarClick()
                    } else {
                        coroutineScope.launch {
                            pagerState.animateScrollToPage(pagerState.currentPage + 1)
                        }
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text(text = if (esUltimaPagina) stringResource(R.string.onboarding_empezar) else stringResource(
                    R.string.onboarding_siguiente
                ))
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun OnboardingPreview() {
    KretoTheme(darkTheme = true) {
        OnboardingContenido(
            pasos = pasosPorDefecto,
            onComenzarClick = {}
        )
    }
}