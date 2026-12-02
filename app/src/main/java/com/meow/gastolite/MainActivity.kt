package com.meow.gastolite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.meow.gastolite.ui.theme.GastoLiteTheme

val fondo = Color(0xFFF3F0FF)
val lavanda = Color(0xFFC9BFF5)
val textoOscuro = Color(0xFF3D3A50)
val bordeSuave = Color(0xFF9D92D6)

class Gasto(val descripcion: String, val monto: Double)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GastoLiteTheme {
                PantallaGastos()
            }
        }
    }
}

@Composable
fun PantallaGastos() {
    var descripcion by remember { mutableStateOf("") }
    var monto by remember { mutableStateOf("") }
    val gastos = remember { mutableStateListOf<Gasto>() }

    val total = gastos.sumOf { it.monto }

    val coloresCampo = OutlinedTextFieldDefaults.colors(
        focusedTextColor = textoOscuro,
        unfocusedTextColor = textoOscuro,
        focusedBorderColor = bordeSuave,
        unfocusedBorderColor = lavanda,
        focusedLabelColor = bordeSuave,
        unfocusedLabelColor = textoOscuro,
        cursorColor = bordeSuave,
        focusedContainerColor = Color.White,
        unfocusedContainerColor = Color.White
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(fondo)
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        Text(
            "Mis gastos",
            style = MaterialTheme.typography.headlineMedium,
            color = textoOscuro
        )
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = descripcion,
            onValueChange = { descripcion = it },
            label = { Text("Descripción") },
            colors = coloresCampo,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = monto,
            onValueChange = { monto = it },
            label = { Text("Monto") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            colors = coloresCampo,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = {
                val valor = monto.toDoubleOrNull()
                if (descripcion.isNotBlank() && valor != null) {
                    gastos.add(Gasto(descripcion, valor))
                    descripcion = ""
                    monto = ""
                }
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = lavanda,
                contentColor = textoOscuro
            )
        ) {
            Text("Agregar gasto")
        }
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(gastos) { gasto ->
                Text(
                    "${gasto.descripcion}: \$${gasto.monto}",
                    color = textoOscuro
                )
            }
        }

        Text(
            "Total: \$$total",
            style = MaterialTheme.typography.titleLarge,
            color = textoOscuro
        )
    }
}