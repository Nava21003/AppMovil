package com.example.arnd02SesionBD.models

import android.content.ContentValues

class UsuarioModel(val id: Int, var usuario: String, var contrasena: String) {
    fun mapForInsert() : ContentValues {
        return ContentValues().apply {
            put("usuario", usuario)
            put("contrasena", contrasena)
        }
    }
    fun mapForUpdate() : ContentValues {
        return ContentValues().apply {
            put("usuario", usuario)
            put("contrasena", contrasena)
        }
    }
}