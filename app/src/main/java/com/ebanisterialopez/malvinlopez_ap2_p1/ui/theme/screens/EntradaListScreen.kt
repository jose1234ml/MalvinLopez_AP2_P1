package com.ebanisterialopez.malvinlopez_ap2_p1.ui.theme.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ebanisterialopez.malvinlopez_ap2_p1.Data.Local.EntradaHuacal
import com.ebanisterialopez.malvinlopez_ap2_p1.ui.theme.viewmodel.EntradaHuacalViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EntradaListScreen(
    viewModel: EntradaHuacalViewModel,
    onAddClick: () -> Unit,
    onEditClick: (EntradaHuacal) -> Unit,
    onDeleteClick: (EntradaHuacal) -> Unit
) {
    val entradas by viewModel.entradas.observeAsState(emptyList())
    val totalCantidad by viewModel.totalCantidad.observeAsState(0)
    val totalValor by viewModel.totalValor.observeAsState(0.0)

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Lista de Entradas", fontSize = 20.sp) }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddClick,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Agregar")
            }
        },
        content = { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
            ) {
                if (entradas.isEmpty()) {
                    Text(
                        text = "No hay entradas registradas",
                        style = MaterialTheme.typography.bodyLarge,
                        modifier = Modifier.padding(16.dp)
                    )
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(vertical = 8.dp)
                    ) {
                        items(entradas) { entrada ->
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clickable { onEditClick(entrada) }
                                    ) {
                                        Text(
                                            text = entrada.nombreCliente,
                                            style = MaterialTheme.typography.titleMedium
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = "Cantidad: ${entrada.cantidad}",
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                        Text(
                                            text = "Precio: $${entrada.precio}",
                                            style = MaterialTheme.typography.bodyMedium
                                        )
                                    }

                                    IconButton(
                                        onClick = { onDeleteClick(entrada) }
                                    ) {
                                        Icon(
                                            Icons.Default.Delete,
                                            contentDescription = "Eliminar",
                                            tint = MaterialTheme.colorScheme.error
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "Total Cantidad: $totalCantidad",
                                style = MaterialTheme.typography.bodyLarge
                            )
                            Text(
                                text = "Total Valor: $${"%.2f".format(totalValor)}",
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }
            }
        }
    )
}