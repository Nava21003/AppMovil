package com.example.arnd02SesionBD.ui

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.arnd02SesionBD.Utils.SessionManager
import com.example.arnd02SesionBD.models.UsuarioModel

class HomeActivity : ComponentActivity() {
    private lateinit var sessionManager: SessionManager
    private lateinit var usuarioSesion: UsuarioModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        sessionManager = SessionManager(this)

        // Verificación de sesión antes de continuar
        val usuario = sessionManager.getUser()
        if (usuario == null) {
            // Redirigir a LoginActivity si no hay usuario
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        // Asignar usuario solo si existe
        usuarioSesion = usuario

        setContent {
            PantallaHome()
        }
    }

    @Composable
    fun PantallaHome() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = "Bienvenido ${usuarioSesion.usuario}")
        }
    }

    @Preview(showBackground = true)
    @Composable
    fun PantallaHomePreview() {
        PantallaHome()
    }
}