package com.example.loginsimple

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

data class EstadoLogin(
    val usuarioActivo: String? = null,
    val totalIngresos: Int = 0,
    val validando: Boolean = false,
    val errorCredenciales: String? = null
)

class LoginViewModel : ViewModel() {

    private val validador = ValidadorLogin()

    private val _estado = MutableLiveData(EstadoLogin())
    val estado: LiveData<EstadoLogin> = _estado

    fun ingresar(usuario: String, contrasena: String) {
        val actual = _estado.value ?: EstadoLogin()
        if (actual.validando || actual.usuarioActivo != null) return

        _estado.value = actual.copy(validando = true, errorCredenciales = null)

        viewModelScope.launch {
            delay(1_000.milliseconds)

            _estado.value = if (validador.validar(usuario, contrasena)) {
                actual.copy(
                    usuarioActivo = usuario,
                    totalIngresos = actual.totalIngresos + 1,
                    errorCredenciales = null
                )
            } else {
                actual.copy(errorCredenciales = "Usuario o contraseña incorrectos.")
            }
        }
    }

    fun limpiarError() {
        val actual = _estado.value ?: return
        if (actual.errorCredenciales != null) {
            _estado.value = actual.copy(errorCredenciales = null)
        }
    }

    fun volverAlLogin() {
        val estadoActual = _estado.value ?: EstadoLogin()
        _estado.value = estadoActual.copy(usuarioActivo = null)
    }
}