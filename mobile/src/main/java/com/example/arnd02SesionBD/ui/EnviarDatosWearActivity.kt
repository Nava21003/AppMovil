package com.example.arnd02SesionBD.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.compose.setContent
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.Button
import androidx.compose.material.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.arnd02SesionBD.Utils.UtilNodeManager
import com.google.android.gms.wearable.Wearable

class EnviarDatosWearActivity : AppCompatActivity() {
    var contadorState = mutableStateOf(0)
    var nodosState = mutableStateOf("")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent{
            pantalla()
            verificarNodosConectados()
            enviarMensaje()
        }
    }

    @Preview
    @Composable
    fun pantalla(){
        Box(modifier = Modifier.fillMaxWidth().padding(40.dp), contentAlignment = Alignment.Center)
        {
            Column {
                Button(onClick = {
                }) {
                    Text("Verificar dispositivos")
                }
            }
        }
        Box(modifier = Modifier.fillMaxWidth().padding(90.dp), contentAlignment = Alignment.Center)
        {
            Column {
                Text("Nodos: ${nodosState.value}", color = Color.Blue)
            }
        }
        Box(modifier = Modifier.fillMaxWidth().padding(150.dp), contentAlignment = Alignment.Center)
        {
            Column {
                Button(onClick = {
                    contadorState.value++
                }) {
                    Text("Total: ${contadorState.value}")
                }
            }
        }
    }

    fun verificarNodosConectados(){
        var nodeClient = Wearable.getNodeClient(this)
        val phoneNodeManager = UtilNodeManager(nodeClient);
        phoneNodeManager.getDispositivoNodeId { dispositivoNodeId ->
            if (dispositivoNodeId != null) {
                nodosState.value = dispositivoNodeId
            } else {
                nodosState.value = "Sin nodos disponibles"
            }
        }
    }

    fun enviarMensaje() {
        if (nodosState.value == "" && nodosState.value == "Sin nodos disponibles") {
            Toast.makeText(this, "Weareable no conectado", Toast.LENGTH_SHORT).show()
            return
        }
        val payload: ByteArray = contadorState.value.toString().toByteArray()
        val sendMessageTask =
            Wearable.getMessageClient(this)
                .sendMessage(nodosState.value, "/del-telefono-al-weareable", payload)
        sendMessageTask.addOnCompleteListener {
            if (it.isSuccessful) {
                Toast.makeText(this, "Mensaje enviado", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "No se logró enviar el mensaje", Toast.LENGTH_SHORT).show()
            }
        }
    }
}