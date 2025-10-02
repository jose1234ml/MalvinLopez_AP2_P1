package com.ebanisterialopez.malvinlopez_ap2_p1.ui.theme.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.ebanisterialopez.malvinlopez_ap2_p1.Data.Local.AppDatabase
import com.ebanisterialopez.malvinlopez_ap2_p1.Data.Local.EntradaHuacal
import com.ebanisterialopez.malvinlopez_ap2_p1.Data.Repository.EntradaHuacalRepository
import kotlinx.coroutines.launch

class EntradaHuacalViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: EntradaHuacalRepository
    val entradas: LiveData<List<EntradaHuacal>>
    val totalCantidad: LiveData<Int?>
    val totalValor: LiveData<Double?>

    init {
        val dao = AppDatabase.getDatabase(application).entradaHuacalDao()
        repository = EntradaHuacalRepository(dao)
        entradas = repository.getAll().asLiveData()
        totalCantidad = repository.totalCantidad().asLiveData()
        totalValor = repository.totalValor().asLiveData()
    }

    fun insert(entrada: EntradaHuacal) = viewModelScope.launch { repository.insert(entrada) }
    fun update(entrada: EntradaHuacal) = viewModelScope.launch { repository.update(entrada) }
    fun delete(entrada: EntradaHuacal) = viewModelScope.launch { repository.delete(entrada) }
}