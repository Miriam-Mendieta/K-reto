package com.mimera.kreto.ui.screens.autenticacion

import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Cake
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.mimera.kreto.R
import com.mimera.kreto.ui.components.KretoLayout
import com.mimera.kreto.ui.theme.KretoTheme
import kotlinx.coroutines.delay
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun RegistroScreen(
    onRegisterSuccess: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: AutenticacionViewModel = viewModel()
) {
    LaunchedEffect(viewModel.registroExitoso) {
        if (viewModel.registroExitoso) {
            delay(1600.milliseconds)
            viewModel.consumirRegistroExitoso()
            onRegisterSuccess()
        }
    }

    RegistroContenido(
        nombre = viewModel.nombreUsuario,
        correo = viewModel.email,
        contrasena = viewModel.password,
        fechaNacimiento = viewModel.fechaNacimiento,
        aceptaTerminos = viewModel.aceptaTerminos,
        nombreError = viewModel.nombreError,
        errorMensaje = viewModel.mensajeError,
        mensajeExito = if (viewModel.registroExitoso) {
            viewModel.mensajeExitoRegistro ?: stringResource(R.string.registroScreen_creacion)
        } else {
            null
        },
        isLoading = viewModel.cargando,
        onNombreChange = viewModel::onNombreUsuarioChange,
        onCorreoChange = viewModel::onEmailChange,
        onContrasenaChange = viewModel::onPasswordChange,
        onFechaNacimientoChange = viewModel::onFechaNacimientoChange,
        onAceptaTerminosChange = viewModel::onAceptaTerminosChange,
        onRegistrarClick = viewModel::registrar,
        onNavigateBack = onNavigateBack,
        modifier = modifier
    )
}

@Composable
fun RegistroContenido(
    nombre: String,
    correo: String,
    contrasena: String,
    fechaNacimiento: String,
    aceptaTerminos: Boolean,
    nombreError: String?,
    errorMensaje: String?,
    mensajeExito: String?,
    isLoading: Boolean,
    onNombreChange: (String) -> Unit,
    onCorreoChange: (String) -> Unit,
    onContrasenaChange: (String) -> Unit,
    onFechaNacimientoChange: (String) -> Unit,
    onAceptaTerminosChange: (Boolean) -> Unit,
    onRegistrarClick: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colorScheme = MaterialTheme.colorScheme
    var mostrarDatePicker by remember { mutableStateOf(false) }
    val datePickerState = rememberDatePickerState()

    if (mostrarDatePicker) {
        DatePickerDialog(
            onDismissRequest = { mostrarDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            onFechaNacimientoChange(formatearFechaUtc(millis))
                        }
                        mostrarDatePicker = false
                    }
                ) {
                    Text(stringResource(R.string.registroScreen_aceptar))
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDatePicker = false }) {
                    Text(stringResource(R.string.registroScreen_cancelar))
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    KretoLayout(
        modifier = modifier,
        lemaPie = stringResource(R.string.lema_inferior),
        onVolverClick = onNavigateBack
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.registroScreen_perfil),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = colorScheme.onBackground,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = stringResource(R.string.registroScreen_koder) +
                        stringResource(R.string.registroScreen_progreso),
                style = MaterialTheme.typography.bodyMedium,
                color = colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(20.dp))

            Surface(
                color = colorScheme.surface,
                shape = MaterialTheme.shapes.large,
                tonalElevation = 1.dp,
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    OutlinedTextField(
                        value = nombre,
                        onValueChange = onNombreChange,
                        label = { Text(stringResource(R.string.registroScreen_nombre)) },
                        singleLine = true,
                        isError = !nombreError.isNullOrBlank(),
                        supportingText = {
                            if (!nombreError.isNullOrBlank()) {
                                Text(
                                    text = nombreError,
                                    color = colorScheme.error
                                )
                            }
                        },
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Person,
                                contentDescription = null,
                                tint = colorScheme.primary
                            )
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Next
                        ),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = colorScheme.primary,
                            unfocusedBorderColor = colorScheme.outlineVariant,
                            focusedTextColor = colorScheme.onSurface,
                            unfocusedTextColor = colorScheme.onSurface,
                            focusedLabelColor = colorScheme.primary,
                            unfocusedLabelColor = colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = correo,
                        onValueChange = onCorreoChange,
                        label = { Text(stringResource(R.string.registroScreen_correo)) },
                        singleLine = true,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Outlined.Email,
                                contentDescription = null,
                                tint = colorScheme.primary
                            )
                        },
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = colorScheme.primary,
                            unfocusedBorderColor = colorScheme.outlineVariant,
                            focusedTextColor = colorScheme.onSurface,
                            unfocusedTextColor = colorScheme.onSurface,
                            focusedLabelColor = colorScheme.primary,
                            unfocusedLabelColor = colorScheme.onSurfaceVariant
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )

                    Box(modifier = Modifier.fillMaxWidth()) {
                        OutlinedTextField(
                            value = fechaNacimiento,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text(stringResource(R.string.registroScreen_fecha)) },
                            placeholder = { Text("DD/MM/AAAA") },
                            singleLine = true,
                            leadingIcon = {
                                IconButton(onClick = { mostrarDatePicker = true }) {
                                    Icon(
                                        imageVector = Icons.Outlined.Cake,
                                        contentDescription = stringResource(R.string.registroScreen_fechaNac),
                                        tint = colorScheme.primary
                                    )
                                }
                            },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = colorScheme.primary,
                                unfocusedBorderColor = colorScheme.outlineVariant,
                                focusedTextColor = colorScheme.onSurface,
                                unfocusedTextColor = colorScheme.onSurface,
                                focusedLabelColor = colorScheme.primary,
                                unfocusedLabelColor = colorScheme.onSurfaceVariant
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )

                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .clickable { mostrarDatePicker = true }
                        )
                    }

                    KretoPasswordField(
                        password = contrasena,
                        onPasswordChange = onContrasenaChange,
                        imeAction = ImeAction.Done
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = aceptaTerminos,
                            onCheckedChange = onAceptaTerminosChange,
                            colors = CheckboxDefaults.colors(
                                checkedColor = colorScheme.primary,
                                uncheckedColor = colorScheme.onSurfaceVariant,
                                checkmarkColor = colorScheme.onPrimary
                            )
                        )
                        Text(
                            text = stringResource(R.string.registroScreen_terminos),
                            style = MaterialTheme.typography.bodySmall,
                            color = colorScheme.onSurfaceVariant
                        )
                    }

                    if (!errorMensaje.isNullOrBlank()) {
                        Text(
                            text = errorMensaje,
                            style = MaterialTheme.typography.bodySmall,
                            color = colorScheme.error,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    if (!mensajeExito.isNullOrBlank()) {
                        Text(
                            text = mensajeExito,
                            style = MaterialTheme.typography.bodySmall,
                            fontWeight = FontWeight.SemiBold,
                            color = colorScheme.secondary,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Button(
                        onClick = onRegistrarClick,
                        enabled = !isLoading,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colorScheme.primary,
                            contentColor = colorScheme.onPrimary
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(22.dp),
                                color = colorScheme.onPrimary,
                                strokeWidth = 2.5.dp
                            )
                        } else {
                            Text(
                                text = stringResource(R.string.registroScreen_registro),
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = stringResource(R.string.registroScreen_tienes),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colorScheme.onSurfaceVariant
                )
                TextButton(onClick = onNavigateBack) {
                    Text(
                        text = stringResource(R.string.registroScreen_inicioSesion),
                        color = colorScheme.secondary,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

        }
    }
}

private fun formatearFechaUtc(millis: Long): String {
    val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).apply {
        timeZone = TimeZone.getTimeZone("UTC")
    }
    return formatter.format(Date(millis))
}

@Preview(showBackground = true)
@Composable
fun RegistroScreenPreview() {
    KretoTheme(darkTheme = true) {
        RegistroContenido(
            nombre = "Elena",
            correo = "elena@kreto.dev",
            contrasena = "password123",
            fechaNacimiento = "15/05/2002",
            aceptaTerminos = true,
            nombreError = null,
            errorMensaje = null,
            mensajeExito = null,
            isLoading = false,
            onNombreChange = {},
            onCorreoChange = {},
            onContrasenaChange = {},
            onFechaNacimientoChange = {},
            onAceptaTerminosChange = {},
            onRegistrarClick = {},
            onNavigateBack = {}
        )
    }
}