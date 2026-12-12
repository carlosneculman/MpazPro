package cl.duoc.mpazpro

import cl.duoc.mpazpro.data.UsuarioRepositorio
import cl.duoc.mpazpro.domain.EstadoRevisionUtp
import cl.duoc.mpazpro.domain.Materia
import cl.duoc.mpazpro.viewmodel.AprendizajeViewModel
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class AprendizajeViewModelTest {

    @Test
    fun `verificarRespuesta correcta marca acierto y guarda progreso en repositorio`() {
        val repoMock = mockk<UsuarioRepositorio>(relaxed = true)
        val viewModel = AprendizajeViewModel(repoMock)

        viewModel.verificarRespuesta("  santiago ", "Santiago")
        assertTrue(viewModel.esCorrecta.value)
        assertEquals("¡Correcto! Respuesta acertada.", viewModel.mensajeFeedback.value)

        viewModel.guardarLeccion("HISTORIA", "1")
        verify(exactly = 1) {
            repoMock.guardarProgresoLeccion("HISTORIA", "1", completada = true)
        }
    }

    @Test
    fun `verificarRespuesta incorrecta descuenta intentos y no guarda progreso`() {
        val repoMock = mockk<UsuarioRepositorio>(relaxed = true)
        val viewModel = AprendizajeViewModel(repoMock)

        viewModel.verificarRespuesta("Valparaíso", "Santiago")
        assertFalse(viewModel.esCorrecta.value)
        assertEquals(2, viewModel.intentosRestantes.value)

        viewModel.guardarLeccion("HISTORIA", "1")
        verify(exactly = 0) {
            repoMock.guardarProgresoLeccion(any(), any(), any())
        }
    }

    @Test
    fun `agotar los 3 intentos bloquea nuevos descuentos`() {
        val repoMock = mockk<UsuarioRepositorio>(relaxed = true)
        val viewModel = AprendizajeViewModel(repoMock)

        repeat(4) {
            viewModel.verificarRespuesta("Incorrecta", "Correcta")
        }

        assertEquals(0, viewModel.intentosRestantes.value)
        assertEquals("Te quedaste sin intentos.", viewModel.mensajeFeedback.value)
    }

    @Test
    fun `filtro y aprobacion de solicitudes UTP actualiza utpState`() {
        val repoMock = mockk<UsuarioRepositorio>(relaxed = true)
        val viewModel = AprendizajeViewModel(repoMock)

        viewModel.seleccionarFiltroUtp(Materia.LENGUAJE)
        assertEquals(Materia.LENGUAJE, viewModel.utpState.value.filtroMateria)
        assertTrue(viewModel.utpState.value.solicitudesFiltradas.all { it.materia == Materia.LENGUAJE })

        val primeraSolicitud = viewModel.utpState.value.solicitudesFiltradas.firstOrNull()
        if (primeraSolicitud != null) {
            viewModel.aprobarSolicitudUtp(primeraSolicitud.id)
            val actualizada = viewModel.utpState.value.solicitudes.find { it.id == primeraSolicitud.id }
            assertEquals(EstadoRevisionUtp.APROBADA, actualizada?.estado)
        }
    }
}