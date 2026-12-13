package cl.duoc.mpazpro

import cl.duoc.mpazpro.data.MedallasRepositorio
import cl.duoc.mpazpro.data.UsuarioRepositorio
import cl.duoc.mpazpro.domain.EstadoLeccion
import cl.duoc.mpazpro.domain.Leccion
import cl.duoc.mpazpro.domain.Materia
import cl.duoc.mpazpro.viewmodel.LeccionViewModel
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class LeccionViewModelTest {
    private val leccion = Leccion(1, "Las vocales", EstadoLeccion.EN_CURSO, respuestaCorrecta = "A")
    private val repo = mockk<UsuarioRepositorio>(relaxed = true) {
        every { leccionesDe(Materia.LENGUAJE) } returns listOf(leccion)
    }
    private val viewModel = LeccionViewModel(repo, mockk<MedallasRepositorio>()).apply {
        cargar(Materia.LENGUAJE, "1")
    }

    @Test
    fun `responder marca si la opcion es correcta`() {
        viewModel.responder(2)
        assertFalse(viewModel.ui.value.esCorrecta)

        viewModel.responder(1)
        assertTrue(viewModel.ui.value.esCorrecta)
    }

    @Test
    fun `no se puede completar con respuesta incorrecta`() {
        viewModel.responder(2)
        viewModel.completar(idUser = 1)

        verify(exactly = 0) { repo.completarLeccion(any(), any()) }
    }
}
