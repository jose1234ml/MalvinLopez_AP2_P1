package com.ebanisterialopez.malvinlopez_ap2_p1.Data.Local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "entradas")
data class EntradaHuacal(
    @PrimaryKey(autoGenerate = true) val idEntrada: Int = 0,
    val fecha: String,
    val nombreCliente: String,
    val cantidad: Int,
    val precio: Double
)