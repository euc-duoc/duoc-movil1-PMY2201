package com.example.loginsimple.view

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.material3.CircularProgressIndicator

@Composable
fun PantallaLogin(
    alIntentarIngreso: (String, String) -> Unit,
    validando: Boolean,
    errorCredenciales: String?,
    alEditar: () -> Unit,
    modifier: Modifier = Modifier
) {
    var usuario by remember { mutableStateOf("") }
    var contrasena by remember { mutableStateOf("") }
    var errorCampos by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Iniciar sesión", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = usuario,
            onValueChange = {
                usuario = it
                errorCampos = null
                alEditar()
            },
            label = { Text("Usuario") },
            singleLine = true,
            enabled = !validando
        )

        OutlinedTextField(
            value = contrasena,
            onValueChange = {
                contrasena = it
                errorCampos = null
                alEditar()
            },
            label = { Text("Contraseña") },
            singleLine = true,
            visualTransformation = PasswordVisualTransformation(),
            enabled = !validando
        )

        (errorCampos ?: errorCredenciales)?.let { mensaje ->
            Text(mensaje, color = MaterialTheme.colorScheme.error)
        }

        if (validando) {
            CircularProgressIndicator()
            Text("Validando credenciales…")
        }

        Button(
            enabled = !validando,
            onClick = {
                val nombreUsuario = usuario.trim()

                if (nombreUsuario.isBlank() || contrasena.isBlank()) {
                    errorCampos = "Completa ambos campos."
                } else {
                    errorCampos = null
                    alIntentarIngreso(nombreUsuario, contrasena)
                }
            }
        ) {
            Text("Ingresar")
        }
    }
}