package com.ebanisterialopez.malvinlopez_ap2_p1.Domain.Usecase

import com.ebanisterialopez.malvinlopez_ap2_p1.Data.Local.EntradaHuacal

class FiltrarEntradasUseCase {
    operator fun invoke(
        entradas: List<EntradaHuacal>,
        nombreCliente: String?,
        fecha: String?
    ): List<EntradaHuacal> {
        return entradas.filter {
            (nombreCliente.isNullOrBlank() || it.nombreCliente.contains(nombreCliente, true)) &&
                    (fecha.isNullOrBlank() || it.fecha == fecha)
        }
    }
}