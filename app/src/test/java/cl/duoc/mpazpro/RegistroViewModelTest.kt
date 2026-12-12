package cl.duoc.mpazpro

import cl.duoc.mpazpro.data.UsuarioRepositorio
import cl.duoc.mpazpro.viewmodel.RegistroViewModel
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test

@OptIn(ExperimentalCoroutinesApi::class)
class RegistroViewModelTest {

    private val dispatcher = StandardTestDispatcher()

    @BeforeEach
    fun setup() {
        Dispatchers.setMain(dispatcher)
    }

    @AfterEach
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `si las contrasenias no coinciden bloquea el registro y no llama al backend`() = runTest(dispatcher) {
        val repoMock = mockk<UsuarioRepositorio>(relaxed = true)
        val viewModel = RegistroViewModel(repoMock)

        viewModel.onNombre("Camila")
        viewModel.onApellido("Soto")
        viewModel.onCorreo("camila@mpaz.cl")
        viewModel.onClave("Clave123")
        viewModel.onRepetir("OtraClave")
        viewModel.registrar()
        advanceUntilIdle()

        assertFalse(viewModel.ui.value.registrado)
        assertNotNull(viewModel.ui.value.repetir.error)
        coVerify(exactly = 0) { repoMock.registrar(any(), any(), any(), any()) }
    }

    @Test
    fun `cuando todos los datos son validos registra usuario exitosamente`() = runTest(dispatcher) {
        val repoMock = mockk<UsuarioRepositorio>()
        coEvery {
            repoMock.registrar("Camila", "Soto", "camila@mpaz.cl", "Clave123")
        } returns null
        val viewModel = RegistroViewModel(repoMock)

        viewModel.onNombre("Camila")
        viewModel.onApellido("Soto")
        viewModel.onCorreo("camila@mpaz.cl")
        viewModel.onClave("Clave123")
        viewModel.onRepetir("Clave123")
        viewModel.registrar()
        advanceUntilIdle()

        assertTrue(viewModel.ui.value.registrado)
        assertNull(viewModel.ui.value.error)
        coVerify(exactly = 1) {
            repoMock.registrar("Camila", "Soto", "camila@mpaz.cl", "Clave123")
        }
    }

    @Test
    fun `cuando el correo ya existe en el servidor muestra error del repositorio`() = runTest(dispatcher) {
        val repoMock = mockk<UsuarioRepositorio>()
        coEvery {
            repoMock.registrar("Camila", "Soto", "camila@mpaz.cl", "Clave123")
        } returns "El correo ya está registrado"
        val viewModel = RegistroViewModel(repoMock)

        viewModel.onNombre("Camila")
        viewModel.onApellido("Soto")
        viewModel.onCorreo("camila@mpaz.cl")
        viewModel.onClave("Clave123")
        viewModel.onRepetir("Clave123")
        viewModel.registrar()
        advanceUntilIdle()

        assertFalse(viewModel.ui.value.registrado)
        assertEquals("El correo ya está registrado", viewModel.ui.value.error)
    }
}