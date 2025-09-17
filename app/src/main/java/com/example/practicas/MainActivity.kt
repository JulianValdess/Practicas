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
import java.util.*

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
    var expresion by remember { mutableStateOf("0") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black)
            .padding(16.dp),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.End
    ) {
        // Display
        Text(
            text = expresion,
            color = Color.White,
            fontSize = 48.sp,
            fontWeight = FontWeight.Light,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            textAlign = TextAlign.End
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Botones
        val filas = listOf(
            listOf("C", "←", "÷"),
            listOf("7", "8", "9", "×"),
            listOf("4", "5", "6", "-"),
            listOf("1", "2", "3", "+"),
            listOf("0", ".", "=")
        )

        for (fila in filas) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                for (simbolo in fila) {
                    CalculadoraBoton(
                        text = simbolo,
                        modifier = Modifier.weight(1f),
                        onClick = {
                            when (simbolo) {
                                "C" -> expresion = "0"
                                "←" -> {
                                    expresion = if (expresion.length > 1) {
                                        expresion.dropLast(1)
                                    } else "0"
                                }
                                "=" -> {
                                    try {
                                        val operacion = expresion
                                            .replace("×", "*")
                                            .replace("÷", "/")
                                        val resultado = evaluarExpresion(operacion)
                                        expresion = resultado.toString()
                                    } catch (e: Exception) {
                                        expresion = "Error"
                                    }
                                }
                                else -> {
                                    expresion = if (expresion == "0" && simbolo != ".") {
                                        simbolo
                                    } else {
                                        expresion + simbolo
                                    }
                                }
                            }
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

fun evaluarExpresion(expresion: String): Double {
    val tokens = StringTokenizer(expresion, "+-*/", true)
    val numeros = Stack<Double>()
    val operadores = Stack<Char>()

    fun aplicarOperacion() {
        if (numeros.size < 2 || operadores.isEmpty()) return
        val b = numeros.pop()
        val a = numeros.pop()
        when (operadores.pop()) {
            '+' -> numeros.push(a + b)
            '-' -> numeros.push(a - b)
            '*' -> numeros.push(a * b)
            '/' -> numeros.push(a / b)
        }
    }

    while (tokens.hasMoreTokens()) {
        val token = tokens.nextToken().trim()
        if (token.isEmpty()) continue
        when {
            token.toDoubleOrNull() != null -> numeros.push(token.toDouble())
            token.length == 1 && "+-*/".contains(token[0]) -> {
                while (operadores.isNotEmpty() && precedencia(operadores.peek()) >= precedencia(token[0])) {
                    aplicarOperacion()
                }
                operadores.push(token[0])
            }
        }
    }

    while (operadores.isNotEmpty()) {
        aplicarOperacion()
    }

    return if (numeros.isNotEmpty()) numeros.pop() else 0.0
}

fun precedencia(op: Char): Int {
    return when (op) {
        '+', '-' -> 1
        '*', '/' -> 2
        else -> 0
    }
}

@Composable
fun CalculadoraBoton(text: String, modifier: Modifier = Modifier, onClick: () -> Unit) {
    val backgroundColor = when (text) {
        "C", "←" -> Color.Gray
        "+", "-", "×", "÷", "=" -> Color(0xFFFF9500)
        else -> Color(0xFF333333)
    }

    val textColor = if (backgroundColor == Color.Gray) Color.Black else Color.White

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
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