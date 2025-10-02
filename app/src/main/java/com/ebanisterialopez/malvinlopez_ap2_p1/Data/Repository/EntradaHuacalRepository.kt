package com.ebanisterialopez.malvinlopez_ap2_p1.Data.Repository

import com.ebanisterialopez.malvinlopez_ap2_p1.Data.Local.EntradaHuacal
import com.ebanisterialopez.malvinlopez_ap2_p1.Data.Local.EntradaHuacalDao
import kotlinx.coroutines.flow.Flow

class EntradaHuacalRepository(private val dao: EntradaHuacalDao) {

    fun getAll(): Flow<List<EntradaHuacal>> = dao.getAll()
    suspend fun insert(entrada: EntradaHuacal) = dao.insert(entrada)
    suspend fun update(entrada: EntradaHuacal) = dao.update(entrada)
    suspend fun delete(entrada: EntradaHuacal) = dao.delete(entrada)
    fun totalCantidad(): Flow<Int?> = dao.totalCantidad()
    fun totalValor(): Flow<Double?> = dao.totalValor()
}