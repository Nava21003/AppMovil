package com.example.arnd02SesionBD.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.wear.compose.material.Text
import com.google.android.gms.wearable.MessageClient
import com.google.android.gms.wearable.MessageEvent
import com.google.android.gms.wearable.Wearable
import java.nio.charset.StandardCharsets


class MainActivity : ComponentActivity(), MessageClient.OnMessageReceivedListener {
    var contadorState = mutableStateOf(0)
    var nodoIdTelefono = mutableStateOf("")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            pantalla()
        }
    }

    @Preview
    @Composable
    fun pantalla() {
        Box(
            modifier = Modifier.fillMaxWidth().padding(top = 60.dp),
            contentAlignment = Alignment.Center
        ) {
            Column {
                Text("Nodo teléfono: ${nodoIdTelefono.value}", color = Color.Blue)
            }
        }
        Box(
            modifier = Modifier.fillMaxWidth().padding(top = 80.dp),
            contentAlignment = Alignment.Center
        ) {
            Column {
                Text("Total: ${contadorState.value}", color = Color.Blue)
            }
        }
    }

    override fun onMessageReceived(p0: MessageEvent) {
            try {
                val s1 = String(p0.data, StandardCharsets.UTF_8)
                val messageEventPath: String = p0.path
                nodoIdTelefono.value = p0.sourceNodeId
                contadorState.value = s1.toInt()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        override fun onPause() {
            super.onPause()
            try {
                Wearable.getMessageClient(this).removeListener(this)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }

        override fun onResume() {
            super.onResume()
            try {
                Wearable.getMessageClient(this).addListener(this)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
}


