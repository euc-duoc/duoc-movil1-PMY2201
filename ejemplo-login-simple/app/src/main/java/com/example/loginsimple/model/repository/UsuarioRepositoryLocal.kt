package com.example.loginsimple.model.repository

import com.example.loginsimple.model.Usuario

class UsuarioRepositoryLocal : UsuarioRepository {
    private val usuarios = listOf(
        Usuario("ana", "Ana"),
        Usuario("pedro", "Pedro"),
        Usuario("camila", "Camila")
    )

    private val credenciales = mapOf(
        "ana" to "1234",
        "pedro" to "5678",
        "camila" to "9012"
    )

    override suspend fun autenticar(
        nombreUsuario: String,
        contrasena: String
    ): Usuario? {

        if (credenciales[nombreUsuario] != contrasena) {
            return null
        }

        return usuarios.find {
            it.nombreUsuario == nombreUsuario
        }
    }
}