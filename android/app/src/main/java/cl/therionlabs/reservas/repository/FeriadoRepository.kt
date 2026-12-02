package cl.therionlabs.reservas.repository

import cl.therionlabs.reservas.data.remote.FeriadosApi
import cl.therionlabs.reservas.data.remote.dto.FeriadoDto
import cl.therionlabs.reservas.model.Feriado
import java.time.LocalDate

/** Repositorio para gestionar la consulta de feriados desde la API externa. */
class FeriadoRepository(
    private val api: FeriadosApi
) {

    suspend fun obtenerFeriadosPorAno(ano: Int = 2026): ResultadoApi<List<Feriado>> = llamar {
        api.obtenerFeriadosPorAno(ano).map { it.aModelo() }
    }
}

private fun FeriadoDto.aModelo(): Feriado {
    val fechaParsed = runCatching { LocalDate.parse(date) }.getOrDefault(LocalDate.now())
    return Feriado(
        nombre = localName ?: name ?: "Feriado",
        fecha = fechaParsed,
        esIrrenunciable = types?.contains("Public") == true,
        tipo = types?.firstOrNull() ?: "General"
    )
}
