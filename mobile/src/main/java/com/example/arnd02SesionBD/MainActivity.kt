package com.example.arnd02SesionBD

import android.content.Context
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Text
import com.example.arnd02SesionBD.ui.EnviarDatosWearActivity
import com.example.arnd02SesionBD.ui.HomeActivity
import com.example.arnd02SesionBD.ui.LoginActivity
import com.example.arnd02SesionBD.ui.RegistroActivity

class MainActivity : AppCompatActivity() {
    lateinit var contexto: Context
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        contexto = this
        setContent {
            pantalla()
        }
    }

    @Preview
    @Composable
    fun pantalla(){
        Box (modifier = Modifier.fillMaxWidth().padding(40.dp), contentAlignment = Alignment.Center)
        {
            Column {
                Button(onClick = { val intent = Intent(contexto,EnviarDatosWearActivity::class.java)
                    startActivity(intent)
                })
                {
                    Text("Enviar datos a wear")
                }
            }
        }

        Box (modifier = Modifier.fillMaxWidth().padding(top = 100.dp), contentAlignment = Alignment.Center)
        {
            Column {
                Button(onClick = {
                    val intent = Intent(contexto, LoginActivity::class.java)
                    startActivity(intent)
                }) {
                    Text("Login")
                }
            }
        }

        Box(modifier = Modifier.fillMaxWidth().padding(top = 150.dp), contentAlignment = Alignment.Center)
        {
            Column {
                Button(onClick = {
                    val intent = Intent(contexto, RegistroActivity::class.java)
                    startActivity(intent)
                })
                {
                    Text("Registrar")
                }
            }
        }
    }
}