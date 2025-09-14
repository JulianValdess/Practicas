package com.example.practicas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.practicas.ui.theme.PracticasTheme

// Modelo de la tarifa ISR Julian Valdes
data class TarifaISR(
    val limInf: Double,
    val limSup: Double?,
    val cuotaFija: Double,
    val porcentaje: Double
)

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
                    MainScreen()
                }
            }
        }
    }
}

@Composable
fun MainScreen() {
    var ingreso by remember { mutableStateOf("") }
    var isr by remember { mutableStateOf("") }
    var sueldoFinal by remember { mutableStateOf("") }

    // Tabla ISR Quincenal
    val tablaQuincenal = listOf(
        TarifaISR(0.01, 368.10, 0.0, 1.92),
        TarifaISR(368.11, 3124.35, 7.05, 6.40),
        TarifaISR(3124.36, 5490.75, 183.45, 10.88),
        TarifaISR(5490.76, 6382.80, 441.00, 16.00),
        TarifaISR(6382.81, 7641.90, 583.65, 17.92),
        TarifaISR(7641.91, 15412.80, 809.25, 21.36),
        TarifaISR(15412.81, 24292.65, 2469.15, 23.52),
        TarifaISR(24292.66, 46378.50, 4557.75, 30.00),
        TarifaISR(46378.51, 61838.10, 11183.40, 32.00),
        TarifaISR(61838.11, 185514.30, 16130.55, 34.00),
        TarifaISR(185514.31, null, 58180.35, 35.00)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Imagen
        Row {
            Image(
                painter = painterResource(id = R.drawable.sat),
                contentDescription = null
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
        // Textfield para ingreso
        OutlinedTextField(
            value = ingreso,
            onValueChange = { ingreso = it },
            label = { Text("Sueldo quincenal") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Botón Calcular
        Button(onClick = {
            val ingresoNum =
                if (ingreso.isNotEmpty()) ingreso.toDouble() else 0.0

            var tarifa: TarifaISR? = null
            for (t in tablaQuincenal) {
                if (ingresoNum >= t.limInf &&
                    (t.limSup == null || ingresoNum <= t.limSup)
                ) {
                    tarifa = t
                    break
                }
            }

            if (tarifa != null) {
                val excedente = ingresoNum - tarifa.limInf
                var isrCalc = (excedente * tarifa.porcentaje / 100) + tarifa.cuotaFija
                var sueldoCalc = ingresoNum - isrCalc

                if (isrCalc < 0) isrCalc = 0.0
                if (sueldoCalc < 0) sueldoCalc = 0.0

                // Redondeo a 2 decimales
                isr = (Math.round(isrCalc * 100) / 100.0).toString()
                sueldoFinal = (Math.round(sueldoCalc * 100) / 100.0).toString()
            } else {
                isr = "0.0"
                sueldoFinal = ingresoNum.toString()
            }
        }) {
            Text("Calcular")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Resultado ISR
        OutlinedTextField(
            value = isr,
            onValueChange = {},
            readOnly = true,
            label = { Text("ISR") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Resultado Sueldo final
        OutlinedTextField(
            value = sueldoFinal,
            onValueChange = {},
            readOnly = true,
            label = { Text("Sueldo Final") },
            modifier = Modifier.fillMaxWidth()
        )
    }
}
