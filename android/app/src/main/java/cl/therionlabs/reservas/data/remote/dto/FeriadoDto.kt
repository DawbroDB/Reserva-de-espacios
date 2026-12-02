package cl.therionlabs.reservas.data.remote.dto

import com.google.gson.annotations.SerializedName

/** DTO para la respuesta de la API pública externa de Feriados de Chile. */
data class FeriadoDto(
    @SerializedName("localName") val localName: String? = null,
    @SerializedName("name") val name: String? = null,
    @SerializedName("date") val date: String,
    @SerializedName("types") val types: List<String>? = null
)
