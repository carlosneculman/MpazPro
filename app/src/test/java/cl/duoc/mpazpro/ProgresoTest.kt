package cl.duoc.mpazpro

import cl.duoc.mpazpro.domain.EstadoLeccion
import cl.duoc.mpazpro.domain.Leccion
import cl.duoc.mpazpro.domain.aplicarProgreso
import org.junit.Assert.assertEquals
import org.junit.Test

class ProgresoTest {
    private val lecciones = (1..3).map { Leccion(it, "Lección $it", EstadoLeccion.BLOQUEADA) }

    private fun estados(completadas: Set<Int>) =
        aplicarProgreso(lecciones, completadas).map { it.estado }

    @Test
    fun sinAvance_soloLaPrimeraEstaDisponible() {
        assertEquals(
            listOf(EstadoLeccion.EN_CURSO, EstadoLeccion.BLOQUEADA, EstadoLeccion.BLOQUEADA),
            estados(emptySet())
        )
    }

    @Test
    fun completarUna_desbloqueaLaSiguiente() {
        assertEquals(
            listOf(EstadoLeccion.COMPLETADA, EstadoLeccion.EN_CURSO, EstadoLeccion.BLOQUEADA),
            estados(setOf(1))
        )
    }
}
