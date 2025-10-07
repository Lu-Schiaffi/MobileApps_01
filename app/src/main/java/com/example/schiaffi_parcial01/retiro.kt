package com.example.schiaffi_parcial01

import java.time.LocalDateTime
import java.util.UUID

data class retiro(
    val id: String = UUID.randomUUID().toString(),
    val monto: Double,
    val from: String,
    val fecha: LocalDateTime

)
