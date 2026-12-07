package com.mimera.kreto

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mimera.kreto.ui.navigation.Navigation
import com.mimera.kreto.ui.screens.autenticacion.AutenticacionViewModel
import com.mimera.kreto.ui.theme.KretoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            KretoTheme(darkTheme = true) {
                val authViewModel: AutenticacionViewModel = viewModel()
                Navigation(authViewModel = authViewModel)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun NavigationPreview() {
    KretoTheme(darkTheme = true) {
        val authViewModel: AutenticacionViewModel = viewModel()
        Navigation(authViewModel = authViewModel)
    }
}