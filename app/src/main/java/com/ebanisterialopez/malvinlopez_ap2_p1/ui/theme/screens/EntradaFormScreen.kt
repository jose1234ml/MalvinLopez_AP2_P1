package com.ebanisterialopez.malvinlopez_ap2_p1.ui.theme.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.ebanisterialopez.malvinlopez_ap2_p1.Data.Local.EntradaHuacal
import com.ebanisterialopez.malvinlopez_ap2_p1.ui.theme.viewmodel.EntradaHuacalViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntradaFormScreen(
    viewModel: EntradaHuacalViewModel,
    entradaId: Int = -1,
    onSave: () -> Unit
) {
    val scope = rememberCoroutineScope()
    var fecha by remember { mutableStateOf("") }
    var cliente by remember { mutableStateOf("") }
    var cantidad by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }


    LaunchedEffect(entradaId, viewModel.entradas) {
        if (entradaId != -1) {
            val entrada = viewModel.entradas.value?.find { it.idEntrada == entradaId }
            entrada?.let {
                fecha = it.fecha
                cliente = it.nombreCliente
                cantidad = it.cantidad.toString()
                precio = it.precio.toString()
            }
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text(if (entradaId == -1) "Nueva Entrada" else "Editar Entrada") }) },
        content = { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = fecha,
                    onValueChange = { fecha = it },
                    label = { Text("Fecha") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = cliente,
                    onValueChange = { cliente = it },
                    label = { Text("Cliente") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = cantidad,
                    onValueChange = { cantidad = it },
                    label = { Text("Cantidad") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = precio,
                    onValueChange = { precio = it },
                    label = { Text("Precio") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth()
                )

                Button(
                    onClick = {
                        val nueva = EntradaHuacal(
                            idEntrada = if (entradaId == -1) 0 else entradaId,
                            fecha = fecha,
                            nombreCliente = cliente,
                            cantidad = cantidad.toIntOrNull() ?: 0,
                            precio = precio.toDoubleOrNull() ?: 0.0
                        )
                        scope.launch {
                            if (entradaId == -1) viewModel.insert(nueva)
                            else viewModel.update(nueva)
                            onSave()
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Guardar")
                }
            }
        }
    )
}