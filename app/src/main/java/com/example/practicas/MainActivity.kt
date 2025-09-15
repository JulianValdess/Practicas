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
            Calculadora()
        }
    }
}

@Composable
fun Calculadora() {
    var display by remember { mutableStateOf("0") }
    var primerNumero by remember { mutableStateOf<Double?>(null) }
    var operador by remember { mutableStateOf<String?>(null) }

    // --- Funciones internas ---
    fun limpiar() {
        display = "0"
        primerNumero = null
        operador = null
    }

    fun borrar() {
        display = if (display.length > 1) display.dropLast(1) else "0"
    }

    fun agregar(simbolo: String) {
        if (simbolo == "." && display.contains(".")) return
        display = if (display == "0") simbolo else display + simbolo
    }

    fun calcularResultado() {
        val partes = display.split(" ")
        if (partes.size < 3) return
        val num1 = partes[0].toDoubleOrNull()
        val op = partes[1]
        val num2 = partes[2].toDoubleOrNull()

        if (num1 != null && num2 != null) {
            val res = when (op) {
                "+" -> num1 + num2
                "-" -> num1 - num2
                "×" -> num1 * num2
                "÷" -> if (num2 != 0.0) num1 / num2 else Double.NaN
                else -> Double.NaN
            }
            display = if (res.isNaN()) "Error" else res.toString().removeSuffix(".0")
            primerNumero = null
            operador = null
        }
    }

    fun agregarOperador(op: String) {
        if (operador != null) {
            calcularResultado() // calcula intermedio si ya hay operador
        }
        primerNumero = display.toDoubleOrNull()
        operador = op
        display += " $op "
    }

    // --- Botón composable ---
    @Composable
    fun Boton(text: String, naranja: Boolean = false, onClick: () -> Unit) {
        val bgColor = when {
            naranja -> Color(0xFFFF9500)
            text == "C" || text == "←" -> Color.Gray
            else -> Color(0xFF333333)
        }
        val textColor = if (bgColor == Color.Gray) Color.Black else Color.White

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier

                .aspectRatio(1f)
                .background(bgColor, CircleShape)
                .clickable { onClick() }
        ) {
            Text(text, fontSize = 28.sp, color = textColor, fontWeight = FontWeight.Bold)
        }
    }

    // --- Layout ---
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.End
    ) {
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

        Spacer(Modifier.height(16.dp))

        val filas = listOf(
            listOf("C" to { limpiar() }, "←" to { borrar() }, "÷" to { agregarOperador("÷") }),
            listOf("7" to { agregar("7") }, "8" to { agregar("8") }, "9" to { agregar("9") }, "×" to { agregarOperador("×") }),
            listOf("4" to { agregar("4") }, "5" to { agregar("5") }, "6" to { agregar("6") }, "-" to { agregarOperador("-") }),
            listOf("1" to { agregar("1") }, "2" to { agregar("2") }, "3" to { agregar("3") }, "+" to { agregarOperador("+") }),
            listOf("0" to { agregar("0") }, "." to { agregar(".") }, "=" to { calcularResultado() })
        )

        filas.forEach { fila ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                fila.forEach { (texto, accion) ->
                    val naranja = texto in listOf("+", "-", "×", "÷", "=")
                    Boton(texto, naranja = naranja, onClick = accion)
                }
            }
            Spacer(Modifier.height(12.dp))
        }
    }
}