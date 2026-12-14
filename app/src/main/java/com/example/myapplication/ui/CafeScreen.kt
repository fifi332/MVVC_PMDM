package com.example.myapplication.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.model.Bebida

@Composable
fun CafeScreen(
    viewModel: CafeViewModel = viewModel()
) {
    val uiState = viewModel.uiState

    CafeContent(
        uiState = uiState,
        onDineroTextoChanged = viewModel::onDineroTextoChanged,
        onInsertarDinero = viewModel::onInsertarDinero,
        onComprarBebida = viewModel::onComprarBebida,
        onLimpiarMaquina = viewModel::onLimpiarMaquina
    )
}

@Composable
fun CafeContent(
    uiState: CafeUiState,
    onDineroTextoChanged: (String) -> Unit,
    onInsertarDinero: () -> Unit,
    onComprarBebida: (Bebida) -> Unit,
    onLimpiarMaquina: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(15.dp)
    ) {
        Text(
            text = "MÁQUINA DE CAFÉ",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = uiState.mensaje,
            modifier = Modifier.padding(12.dp)
        )

        Text("Saldo: %.2f €".format(uiState.saldo))

        Text("Insertar dinero")

        TextField(
            value = uiState.dineroTexto,
            onValueChange = onDineroTextoChanged,
            label = { Text("Cuánto quieres añadir") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
        )

        Button(
            onClick = onInsertarDinero,
            enabled = !uiState.preparando
        ) {
            Text("Insertar dinero")
        }

        Text("Elegir bebida")

        uiState.bebidas.forEach { bebida ->
            Button(
                onClick = { onComprarBebida(bebida) },
                enabled = !uiState.preparando
            ) {
                Text("${bebida.nombre} - %.2f €".format(bebida.precio))
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Button(
            onClick = onLimpiarMaquina,
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary
            )
        ) {
            Text("Limpiar")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CafePreview() {
    MaterialTheme {
        CafeContent(
            uiState = CafeUiState(saldo = 3.50, mensaje = "Saldo: 3,50 €"),
            onDineroTextoChanged = {},
            onInsertarDinero = {},
            onComprarBebida = {},
            onLimpiarMaquina = {}
        )
    }
}