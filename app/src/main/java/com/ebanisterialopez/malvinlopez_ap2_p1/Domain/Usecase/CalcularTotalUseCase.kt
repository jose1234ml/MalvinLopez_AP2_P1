package com.ebanisterialopez.malvinlopez_ap2_p1.Domain.Usecase

import com.ebanisterialopez.malvinlopez_ap2_p1.Data.Local.EntradaHuacal

class CalcularTotalUseCase {
    operator fun invoke(entradas: List<EntradaHuacal>): Double {
        return entradas.sumOf { it.cantidad * it.precio }
    }
}