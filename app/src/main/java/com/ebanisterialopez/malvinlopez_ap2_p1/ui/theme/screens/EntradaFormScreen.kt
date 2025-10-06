package com.ebanisterialopez.malvinlopez_ap2_p1.ui.theme.screens

import androidx.compose.foundation.clickable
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
import java.text.SimpleDateFormat
import java.util.*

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

    var fechaError by remember { mutableStateOf<String?>(null) }
    var clienteError by remember { mutableStateOf<String?>(null) }
    var cantidadError by remember { mutableStateOf<String?>(null) }
    var precioError by remember { mutableStateOf<String?>(null) }


    var showDatePicker by remember { mutableStateOf(false) }


    val dateFormatter = remember { SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()) }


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

    fun validarCampos(): Boolean {
        fechaError = ValidacionesEntrada.validarFecha(fecha)
        clienteError = ValidacionesEntrada.validarCliente(cliente)
        cantidadError = ValidacionesEntrada.validarCantidad(cantidad)
        precioError = ValidacionesEntrada.validarPrecio(precio)
        return listOf(fechaError, clienteError, cantidadError, precioError).all { it == null }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(if (entradaId == -1) "Nueva Entrada" else "Editar Entrada") })
        },
        content = { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Campo FECHA (con DatePicker)
                OutlinedTextField(
                    value = fecha,
                    onValueChange = { },
                    label = { Text("Fecha") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showDatePicker = true },
                    enabled = false,
                    isError = fechaError != null,
                    readOnly = true
                )
                fechaError?.let {
                    Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                }

                if (showDatePicker) {
                    DatePickerDialog(
                        onDismissRequest = { showDatePicker = false },
                        confirmButton = {
                            TextButton(onClick = { showDatePicker = false }) {
                                Text("Aceptar")
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = { showDatePicker = false }) {
                                Text("Cancelar")
                            }
                        }
                    ) {
                        val datePickerState = rememberDatePickerState()
                        DatePicker(state = datePickerState)

                        LaunchedEffect(datePickerState.selectedDateMillis) {
                            datePickerState.selectedDateMillis?.let {
                                val date = Date(it)
                                fecha = dateFormatter.format(date)
                            }
                        }
                    }
                }

                // Campo CLIENTE
                OutlinedTextField(
                    value = cliente,
                    onValueChange = { cliente = it },
                    label = { Text("Cliente") },
                    modifier = Modifier.fillMaxWidth(),
                    isError = clienteError != null
                )
                clienteError?.let {
                    Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                }

                // Campo CANTIDAD
                OutlinedTextField(
                    value = cantidad,
                    onValueChange = { cantidad = it },
                    label = { Text("Cantidad") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    isError = cantidadError != null
                )
                cantidadError?.let {
                    Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                }

                // Campo PRECIO
                OutlinedTextField(
                    value = precio,
                    onValueChange = { precio = it },
                    label = { Text("Precio") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    modifier = Modifier.fillMaxWidth(),
                    isError = precioError != null
                )
                precioError?.let {
                    Text(it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodySmall)
                }

                // Botón GUARDAR
                Button(
                    onClick = {
                        if (validarCampos()) {
                            val nueva = EntradaHuacal(
                                idEntrada = if (entradaId == -1) 0 else entradaId,
                                fecha = fecha,
                                nombreCliente = cliente,
                                cantidad = cantidad.toInt(),
                                precio = precio.toDouble()
                            )
                            scope.launch {
                                if (entradaId == -1) viewModel.insert(nueva)
                                else viewModel.update(nueva)
                                onSave()
                            }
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