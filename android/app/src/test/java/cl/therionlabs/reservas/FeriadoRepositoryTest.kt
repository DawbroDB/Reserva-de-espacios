package cl.therionlabs.reservas

import cl.therionlabs.reservas.data.remote.FeriadosApiClient
import cl.therionlabs.reservas.repository.FeriadoRepository
import cl.therionlabs.reservas.repository.ResultadoApi
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class FeriadoRepositoryTest {

    @Test
    fun testObtenerFeriadosDesdeApiExterna() = runTest {
        val repositorio = FeriadoRepository(FeriadosApiClient.api)
        val resultado = repositorio.obtenerFeriadosPorAno(2026)

        assertTrue("El resultado debería ser Exito", resultado is ResultadoApi.Exito)
        val lista = (resultado as ResultadoApi.Exito).datos
        println("Feriados obtenidos exitosamente de la API externa: ${lista.size} feriados")
        lista.take(5).forEach { f ->
            println(" - ${f.nombre} (${f.fecha}) | Tipo: ${f.tipo}")
        }
        assertTrue("La lista de feriados no debería estar vacía", lista.isNotEmpty())
        assertNotNull(lista.first().nombre)
    }
}
