package cl.therionlabs.reservas.model

import java.time.LocalDate

/** Modelo de dominio para representar un feriado de Chile en la app. */
data class Feriado(
    val nombre: String,
    val fecha: LocalDate,
    val esIrrenunciable: Boolean,
    val tipo: String
)
