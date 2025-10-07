package com.example.schiaffi_parcial01

import java.util.UUID

data class cajaAhorro(
    val id: String = UUID.randomUUID().toString(),
    val numCuenta: String,
    var saldo: Double,
)
