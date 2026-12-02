package cl.therionlabs.reservas.data.remote

import cl.therionlabs.reservas.data.remote.dto.FeriadoDto
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Contrato Retrofit para la API pública internacional de Feriados por país (Chile - CL).
 */
interface FeriadosApi {

    @GET("v3/PublicHolidays/{ano}/CL")
    suspend fun obtenerFeriadosPorAno(@Path("ano") ano: Int): List<FeriadoDto>
}
