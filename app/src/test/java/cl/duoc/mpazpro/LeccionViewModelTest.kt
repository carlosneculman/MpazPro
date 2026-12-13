package cl.duoc.mpazpro

import cl.duoc.mpazpro.data.MedallasRepositorio
import cl.duoc.mpazpro.data.UsuarioRepositorio
import cl.duoc.mpazpro.domain.EstadoLeccion
import cl.duoc.mpazpro.domain.Leccion
import cl.duoc.mpazpro.domain.Materia
import cl.duoc.mpazpro.model.Pokemon
import cl.duoc.mpazpro.viewmodel.LeccionViewModel
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.setMain
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

@OptIn(ExperimentalCoroutinesApi::class)
class LeccionViewModelTest {
    private val leccion = Leccion(1, "Las vocales", EstadoLeccion.EN_CURSO, respuestaCorrecta = "A")
    private val repo = mockk<UsuarioRepositorio>(relaxed = true) {
        every { observarLecciones(Materia.LENGUAJE) } returns flowOf(listOf(leccion))
    }
    private val medallas = mockk<MedallasRepositorio> {
        coEvery { otorgar(any(), any(), any()) } returns Pokemon()
    }
    private lateinit var viewModel: LeccionViewModel

    @BeforeEach
    fun setup() {
        Dispatchers.setMain(UnconfinedTestDispatcher())
        viewModel = LeccionViewModel(repo, medallas)
        viewModel.cargar(Materia.LENGUAJE, "1")
    }

    @AfterEach
    fun tearDown() {
        Dispatchers.resetMain()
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

        coVerify(exactly = 0) { repo.completarLeccion(any(), any()) }
    }

    @Test
    fun `completar con respuesta correcta guarda el avance`() {
        viewModel.responder(1)
        viewModel.completar(idUser = 1)

        coVerify(exactly = 1) { repo.completarLeccion(Materia.LENGUAJE, 1) }
    }
}
