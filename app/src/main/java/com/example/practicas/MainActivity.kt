package com.example.practicas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculadoraApp()
        }
    }
}

@Composable
fun CalculadoraApp() {
    var display by remember { mutableStateOf("0") }
    var operador by remember { mutableStateOf<String?>(null) }
    var primerNumero by remember { mutableStateOf<Double?>(null) }

    // 👉 Funciones directas
    fun limpiar() {
        display = "0"
        operador = null
        primerNumero = null
    }

    fun borrar() {
        display = if (display.length > 1) display.dropLast(1) else "0"
    }

    fun sumar() {
        primerNumero = display.toDoubleOrNull()
        operador = "+"
        display = "0"
    }

    fun restar() {
        primerNumero = display.toDoubleOrNull()
        operador = "-"
        display = "0"
    }

    fun multiplicar() {
        primerNumero = display.toDoubleOrNull()
        operador = "×"
        display = "0"
    }

    fun dividir() {
        primerNumero = display.toDoubleOrNull()
        operador = "÷"
        display = "0"
    }

    fun resultado() {
        val segundo = display.toDoubleOrNull()
        if (primerNumero != null && segundo != null && operador != null) {
            val res = when (operador) {
                "+" -> primerNumero!! + segundo
                "-" -> primerNumero!! - segundo
                "×" -> primerNumero!! * segundo
                "÷" -> if (segundo != 0.0) primerNumero!! / segundo else Double.NaN
                else -> Double.NaN
            }
            display = if (res.isNaN()) "Error" else res.toString()
            operador = null
            primerNumero = null
        }
    }

    fun agregar(simbolo: String) {
        display = if (display == "0") simbolo else display + simbolo
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.End
    ) {
        // Pantalla
        Text(
            text = display,
            color = Color.White,
            fontSize = 48.sp,
            fontWeight = FontWeight.Light,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            textAlign = TextAlign.End
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Fila 1
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            CalculadoraBoton("C") { limpiar() }
            CalculadoraBoton("←") { borrar() }
            CalculadoraBoton("÷", naranja = true) { dividir() }
        }
        Spacer(Modifier.height(12.dp))

        // Fila 2
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            CalculadoraBoton("7") { agregar("7") }
            CalculadoraBoton("8") { agregar("8") }
            CalculadoraBoton("9") { agregar("9") }
            CalculadoraBoton("×", naranja = true) { multiplicar() }
        }
        Spacer(Modifier.height(12.dp))

        // Fila 3
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            CalculadoraBoton("4") { agregar("4") }
            CalculadoraBoton("5") { agregar("5") }
            CalculadoraBoton("6") { agregar("6") }
            CalculadoraBoton("-", naranja = true) { restar() }
        }
        Spacer(Modifier.height(12.dp))

        // Fila 4
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            CalculadoraBoton("1") { agregar("1") }
            CalculadoraBoton("2") { agregar("2") }
            CalculadoraBoton("3") { agregar("3") }
            CalculadoraBoton("+", naranja = true) { sumar() }
        }
        Spacer(Modifier.height(12.dp))

        // Fila 5
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            CalculadoraBoton("0", anchoDoble = true) { agregar("0") }
            CalculadoraBoton(".") { agregar(".") }
            CalculadoraBoton("=", naranja = true) { resultado() }
        }
    }
}

@Composable
fun CalculadoraBoton(
    text: String,
    naranja: Boolean = false,
    anchoDoble: Boolean = false,
    onClick: () -> Unit
) {
    val backgroundColor =
        if (naranja) Color(0xFFFF9500)
        else if (text == "C" || text == "←") Color.Gray
        else Color(0xFF333333)

    val textColor = if (backgroundColor == Color.Gray) Color.Black else Color.White

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .then(if (anchoDoble) Modifier.weight(2f) else Modifier.weight(1f))
            .aspectRatio(1f)
            .background(backgroundColor, shape = CircleShape)
            .clickable { onClick() }
    ) {
        Text(
            text = text,
            fontSize = 28.sp,
            color = textColor,
            fontWeight = FontWeight.Bold
        )
    }
}
