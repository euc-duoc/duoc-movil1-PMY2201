package com.example.loginsimple

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import com.example.loginsimple.ui.theme.LoginSimpleTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.runtime.livedata.observeAsState
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.loginsimple.model.repository.UsuarioRepositoryLocal
import com.example.loginsimple.view.PantallaBienvenida
import com.example.loginsimple.view.PantallaLogin
import com.example.loginsimple.viewmodel.EstadoLogin
import com.example.loginsimple.viewmodel.LoginViewModel


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LoginSimpleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppLogin(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

private val loginViewModelFactory = viewModelFactory {
    initializer {
        LoginViewModel(repository = UsuarioRepositoryLocal())
    }
}

@Composable
fun AppLogin(
    modifier: Modifier = Modifier,
    loginViewModel: LoginViewModel = viewModel(factory = loginViewModelFactory)
) {
    val estado by loginViewModel.estado.observeAsState(EstadoLogin())
    val usuario = estado.usuarioActivo

    val visibilidadLogin = remember {
        MutableTransitionState(false)
    }

    LaunchedEffect(usuario) {
        visibilidadLogin.targetState = usuario == null
    }

    Box(modifier = modifier.fillMaxSize()) {
        AnimatedVisibility(
            visibleState = visibilidadLogin,
            enter = fadeIn(animationSpec = tween(400)),
            exit = fadeOut(animationSpec = tween(250))
        ) {
            PantallaLogin(
                alIntentarIngreso = loginViewModel::ingresar,
                validando = estado.validando,
                errorCredenciales = estado.errorCredenciales,
                alEditar = loginViewModel::limpiarError
            )
        }

        if (
            usuario != null &&
            visibilidadLogin.isIdle &&
            !visibilidadLogin.currentState
        ) {
            PantallaBienvenida(
                usuario = usuario,
                totalIngresos = estado.totalIngresos,
                alVolver = loginViewModel::volverAlLogin
            )
        }
    }
}