package com.example.arnd02SesionBD.ui

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.material.Button
import androidx.compose.runtime.mutableStateOf
import androidx.compose.material.Text
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun contador(totalState: MutableState<Int> = remember { mutableStateOf(0) }){
    Box(modifier = Modifier.fillMaxWidth().padding(30.dp),
        contentAlignment = Alignment.Center) {
        Column {
            Button(onClick = {
                totalState.value = totalState.value + 1
                Log.i("Angel", totalState.value.toString())
            }){
                Text("Total:${totalState.value}")
            }
        }
    }
}