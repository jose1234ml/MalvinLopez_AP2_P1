package com.ebanisterialopez.malvinlopez_ap2_p1.Data.Local

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface EntradaHuacalDao {

    @Query("SELECT * FROM entradas ORDER BY idEntrada DESC")
    fun getAll(): Flow<List<EntradaHuacal>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entrada: EntradaHuacal)

    @Update
    suspend fun update(entrada: EntradaHuacal)

    @Delete
    suspend fun delete(entrada: EntradaHuacal)

    @Query("SELECT SUM(cantidad) FROM entradas")
    fun totalCantidad(): Flow<Int?>

    @Query("SELECT SUM(cantidad * precio) FROM entradas")
    fun totalValor(): Flow<Double?>
}