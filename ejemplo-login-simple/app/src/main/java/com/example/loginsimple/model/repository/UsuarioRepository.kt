package com.example.loginsimple.model.repository

import com.example.loginsimple.model.Usuario

interface UsuarioRepository {
    suspend fun autenticar(
        nombreUsuario: String,
        contrasena: String
    ): Usuario?
}