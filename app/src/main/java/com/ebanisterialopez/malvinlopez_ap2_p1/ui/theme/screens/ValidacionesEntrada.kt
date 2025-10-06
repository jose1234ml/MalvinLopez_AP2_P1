package com.ebanisterialopez.malvinlopez_ap2_p1.ui.theme.screens



object ValidacionesEntrada {

    fun validarFecha(fecha: String): String? {
        if (fecha.isBlank()) return "La fecha no puede estar vacía"


        val formatoValido = Regex("""^(\d{2}/\d{2}/\d{4}|\d{4}-\d{2}-\d{2})$""")
        if (!formatoValido.matches(fecha))
            return "Formato de fecha inválido (use dd/MM/yyyy o yyyy-MM-dd)"

        return null
    }

    fun validarCliente(cliente: String): String? {
        if (cliente.isBlank()) return "Debe ingresar el nombre del cliente"
        if (cliente.length < 3) return "El nombre es demasiado corto"
        return null
    }

    fun validarCantidad(cantidad: String): String? {
        val valor = cantidad.toIntOrNull()
        if (valor == null) return "Debe ingresar un número válido"
        if (valor <= 0) return "La cantidad debe ser mayor a 0"
        return null
    }

    fun validarPrecio(precio: String): String? {
        val valor = precio.toDoubleOrNull()
        if (valor == null) return "Debe ingresar un número válido"
        if (valor <= 0) return "El precio debe ser mayor a 0"
        return null
    }
}