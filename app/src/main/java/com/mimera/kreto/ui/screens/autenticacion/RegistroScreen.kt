package com.mimera.kreto.ui.screens.autenticacion

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.outlined.CalendarToday
import androidx.compose.material.icons.outlined.PersonAddAlt
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

private val FondoRegistroKReto = Color(0xFF0E0D12)
private val CampoOscuroKReto = Color(0xFF1A1821)
private val BordeCampoKReto = Color(0xFF33303D)
private val MoradoBotonKReto = Color(0xFF7A56E1)
private val ErrorRojoKReto = Color(0xFFD96B62)

@Composable
fun RegistroScreen(
    viewModel: AutenticacionViewModel,
    onRegisterSuccess: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    LaunchedEffect(viewModel.autenticado) {
        if (viewModel.autenticado) {
            viewModel.consumirAutenticacion()
            onRegisterSuccess()
        }
    }

    RegistroContenido(
        nombreUsuario = viewModel.nombreUsuario,
        email = viewModel.email,
        password = viewModel.password,
        fechaNacimiento = viewModel.fechaNacimiento,
        aceptaTerminos = viewModel.aceptaTerminos,
        nombreError = viewModel.nombreError,
        cargando = viewModel.cargando,
        mensajeError = viewModel.mensajeError,
        onNombreUsuarioChange = viewModel::onNombreUsuarioChange,
        onEmailChange = viewModel::onEmailChange,
        onPasswordChange = viewModel::onPasswordChange,
        onFechaNacimientoChange = viewModel::onFechaNacimientoChange,
        onAceptaTerminosChange = viewModel::onAceptaTerminosChange,
        onCrearPerfilClick = viewModel::registrar,
        onNavigateBack = {
            viewModel.limpiarFormulario()
            onNavigateBack()
        },
        modifier = modifier
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistroContenido(
    nombreUsuario: String,
    email: String,
    password: String,
    fechaNacimiento: String,
    aceptaTerminos: Boolean,
    nombreError: String?,
    cargando: Boolean,
    mensajeError: String?,
    onNombreUsuarioChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onFechaNacimientoChange: (String) -> Unit,
    onAceptaTerminosChange: (Boolean) -> Unit,
    onCrearPerfilClick: () -> Unit,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var passwordVisible by remember { mutableStateOf(false) }
    var mostrarDatePicker by remember { mutableStateOf(false) }

    if (mostrarDatePicker) {
        val datePickerState = rememberDatePickerState()
        DatePickerDialog(
            onDismissRequest = { mostrarDatePicker = false },
            confirmButton = {
                TextButton(
                    onClick = {
                        datePickerState.selectedDateMillis?.let { millis ->
                            val formatter = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).apply {
                                timeZone = TimeZone.getTimeZone("UTC")
                            }
                            onFechaNacimientoChange(formatter.format(Date(millis)))
                        }
                        mostrarDatePicker = false
                    }
                ) {
                    Text("Aceptar")
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDatePicker = false }) {
                    Text("Cancelar")
                }
            }
        ) {
            DatePicker(state = datePickerState)
        }
    }

    val coloresCampo = OutlinedTextFieldDefaults.colors(
        focusedContainerColor = CampoOscuroKReto,
        unfocusedContainerColor = CampoOscuroKReto,
        errorContainerColor = CampoOscuroKReto,
        focusedBorderColor = MoradoBotonKReto,
        unfocusedBorderColor = BordeCampoKReto,
        errorBorderColor = ErrorRojoKReto,
        focusedTextColor = Color(0xFFF3EFFA),
        unfocusedTextColor = Color(0xFFF3EFFA),
        focusedPlaceholderColor = Color(0xFF7B768B),
        unfocusedPlaceholderColor = Color(0xFF7B768B)
    )

    Surface(
        modifier = modifier.fillMaxSize(),
        color = FondoRegistroKReto
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp, vertical = 20.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.padding(top = 8.dp)
            ) {
                IconButton(onClick = onNavigateBack) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = "Volver",
                        tint = Color(0xFFF3EFFA)
                    )
                }
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Crear perfil",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Medium,
                    color = Color(0xFFF3EFFA)
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Text(
                text = "¡HOLA, KODER!",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Guarda tus logros. Supera tus límites.",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF8E899B)
            )

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = "Nombre *",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFE6E1EC)
            )
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = nombreUsuario,
                onValueChange = onNombreUsuarioChange,
                isError = nombreError != null,
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                colors = coloresCampo,
                modifier = Modifier.fillMaxWidth()
            )
            if (nombreError != null) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "! $nombreError",
                    style = MaterialTheme.typography.bodySmall,
                    color = ErrorRojoKReto
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Email",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFE6E1EC)
            )
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = email,
                onValueChange = onEmailChange,
                placeholder = { Text("alex@email.com") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true,
                shape = RoundedCornerShape(10.dp),
                colors = coloresCampo,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Contraseña",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFE6E1EC)
            )
            Spacer(modifier = Modifier.height(6.dp))
            OutlinedTextField(
                value = password,
                onValueChange = onPasswordChange,
                singleLine = true,
                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility,
                            contentDescription = if (passwordVisible) "Ocultar contraseña" else "Mostrar contraseña",
                            tint = Color(0xFF9E98AE)
                        )
                    }
                },
                shape = RoundedCornerShape(10.dp),
                colors = coloresCampo,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(14.dp))

            Text(
                text = "Fecha de nacimiento",
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFFE6E1EC)
            )
            Spacer(modifier = Modifier.height(6.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { mostrarDatePicker = true }
            ) {
                OutlinedTextField(
                    value = fechaNacimiento,
                    onValueChange = {},
                    readOnly = true,
                    enabled = false,
                    placeholder = { Text("Seleccionar fecha") },
                    trailingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.CalendarToday,
                            contentDescription = "Seleccionar fecha",
                            tint = Color(0xFF9E98AE)
                        )
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(10.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        disabledContainerColor = CampoOscuroKReto,
                        disabledBorderColor = BordeCampoKReto,
                        disabledTextColor = Color(0xFFF3EFFA),
                        disabledPlaceholderColor = Color(0xFF7B768B)
                    ),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { onAceptaTerminosChange(!aceptaTerminos) }
            ) {
                Checkbox(
                    checked = aceptaTerminos,
                    onCheckedChange = onAceptaTerminosChange,
                    colors = CheckboxDefaults.colors(
                        checkedColor = MoradoBotonKReto,
                        uncheckedColor = Color(0xFF6B657B)
                    )
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Acepto los términos y la política de privacidad.",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFD5D0E2)
                )
            }

            if (mensajeError != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = mensajeError,
                    style = MaterialTheme.typography.bodySmall,
                    color = ErrorRojoKReto
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            Button(
                onClick = onCrearPerfilClick,
                enabled = !cargando,
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MoradoBotonKReto,
                    contentColor = Color.White
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            ) {
                if (cargando) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(22.dp),
                        strokeWidth = 2.dp,
                        color = Color.White
                    )
                } else {
                    Text(
                        text = "Crear perfil",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Icon(
                        imageVector = Icons.Outlined.PersonAddAlt,
                        contentDescription = null,
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            TextButton(
                onClick = onNavigateBack,
                modifier = Modifier.align(Alignment.CenterHorizontally)
            ) {
                Text(
                    text = "¿Ya tienes perfil? Inicia sesión",
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFFD5D0E2)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun RegistroScreenPreview() {
    MaterialTheme {
        RegistroContenido(
            nombreUsuario = "",
            email = "alex@email.com",
            password = "password123",
            fechaNacimiento = "",
            aceptaTerminos = false,
            nombreError = "El nombre es obligatorio",
            cargando = false,
            mensajeError = null,
            onNombreUsuarioChange = {},
            onEmailChange = {},
            onPasswordChange = {},
            onFechaNacimientoChange = {},
            onAceptaTerminosChange = {},
            onCrearPerfilClick = {},
            onNavigateBack = {}
        )
    }
}