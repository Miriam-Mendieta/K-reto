package com.mimera.k_reto.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.mimera.k_reto.R
import com.mimera.k_reto.ui.theme.KretoTheme
import com.mimera.k_reto.ui.theme.kretoBackground
import com.mimera.k_reto.ui.theme.kretoPrimary
import com.mimera.k_reto.ui.theme.kretoSurface
import com.mimera.k_reto.ui.theme.kretoTextoPrincipal
import com.mimera.k_reto.ui.theme.kretoTextoSecundario


@Composable //Le dice a Compose que esta función va a dibujar elementos de interfaz.
fun CargaScreen() {
    Column( //Coloca los elementos uno debajo de otro en vertical.
        modifier = Modifier
            .fillMaxSize()//ocupa toda la pantalla
            .background(kretoBackground),//pinta el fondo
        verticalArrangement = Arrangement.SpaceEvenly,//reparte el espacio vertical sobrante de forma equitativa
        horizontalAlignment = Alignment.CenterHorizontally,  //centra izquierda a derecha

    ) {
        Image(
            painter = painterResource(id = R.drawable.logokreto), //busca el recurso y lo dibuja
            contentDescription = "Logotipo de K-reto", //servicios de accesibilidad
            modifier = Modifier.size(220.dp) //de ancho y alto en unidades independientes de densidad (dp).
        )

        Text(
            text = stringResource(R.string.reto),
            color = kretoTextoPrincipal,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(24.dp))
        LinearProgressIndicator(
            color = kretoPrimary,
            trackColor = kretoSurface,
            modifier = Modifier
                .fillMaxWidth(0.55f)
                .height(4.dp)
        )
        Text(
            text = stringResource(R.string.preparando),
            color = kretoTextoSecundario,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = stringResource(R.string.juega),
            color = kretoTextoSecundario,
            fontSize = 16.sp,
            letterSpacing = 1.5.sp,
            textAlign = TextAlign.Center
        )
    }
}


@Preview(showBackground = true)
@Composable
fun CargaScreenPreview() {
    KretoTheme(darkTheme = true) {
        CargaScreen()
    }
}

