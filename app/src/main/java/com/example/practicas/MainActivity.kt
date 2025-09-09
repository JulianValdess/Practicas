package com.example.practicas

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.practicas.ui.theme.PracticasTheme
import java.nio.file.WatchEvent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticasTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Inicio()
                }

            }
        }
    }
}
@Preview(showBackground = true)
@Composable
fun Inicio(){

    var valorA by remember { mutableStateOf("") }
    var valorB by remember { mutableStateOf("") }
    val context = LocalContext.current
    var Resultado by remember { mutableStateOf("") }

    Column(modifier=Modifier
        .fillMaxSize()
        .padding(10.dp,30.dp,10.dp,10.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
        Row(modifier=Modifier.padding(30.dp)){

        }
        Row(modifier=Modifier.padding(0.dp,0.dp,0.dp,30.dp)){
            // TextField con Label and PlaceHolder

        }
        Row(modifier=Modifier.padding(0.dp,0.dp,0.dp,30.dp)){

        }
        Row(modifier=Modifier.padding(0.dp,0.dp,0.dp,30.dp)){
            OutlinedTextField(
                value= valorA,
                label={Text("Nombre")},
                onValueChange ={valorA=it}
            )
        }
        Row(modifier=Modifier.padding(0.dp,0.dp,0.dp,30.dp)){
            OutlinedTextField(
                value= valorB,
                label={Text("Apellido")},
                onValueChange ={valorB=it}
            )
        }
        Row(modifier=Modifier.padding(20.dp)) {
            OutlinedButton(onClick = { /*TODO*/
                val a = valorA.toInt()
                val b = valorB.toInt()
                val c = a+b
                Resultado = c.toString()

            }
            ) {
                Text("Enviar")
            }

        }
        Row(modifier=Modifier.padding(0.dp,0.dp,0.dp,30.dp)){
            OutlinedTextField(
                value= Resultado,
                label={Text("Resultado")},
                onValueChange ={Resultado=it}
            )
        }
    }
}