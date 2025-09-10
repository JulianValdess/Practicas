package com.example.practicas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.practicas.ui.theme.PracticasTheme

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
fun Inicio() {
    var valorA by remember { mutableStateOf("") }
    var valorB by remember { mutableStateOf("") }
    var resultado by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp, 30.dp, 10.dp, 10.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Campo Nombre
        Row(modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 30.dp)) {
            OutlinedTextField(
                value = valorA,
                label = { Text("Nombre") },
                onValueChange = { valorA = it }
            )
        }

        // Campo Apellido
        Row(modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 30.dp)) {
            OutlinedTextField(
                value = valorB,
                label = { Text("Apellido") },
                onValueChange = { valorB = it }
            )
        }

        // Botones
        Row(modifier = Modifier.padding(20.dp)) {
            OutlinedButton(onClick = {
                // Al presionar Enviar, concatenamos Nombre + Apellido
                resultado = "$valorA $valorB"
            }) {
                Text("Enviar")
            }

            Button(
                onClick = {
                    // Limpiar todos los campos
                    valorA = ""
                    valorB = ""
                    resultado = ""
                },
                modifier = Modifier.padding(start = 10.dp)
            ) {
                Text("Borrar")
            }
        }

        // Resultado
        Row(modifier = Modifier.padding(0.dp, 0.dp, 0.dp, 30.dp)) {
            OutlinedTextField(
                value = resultado,
                label = { Text("Resultado") },
                onValueChange = { resultado = it },
                readOnly = true // Para que no se edite manualmente
            )
        }
    }
}
