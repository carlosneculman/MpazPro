package cl.duoc.mpazpro

import cl.duoc.mpazpro.data.UsuarioRepositorio
import cl.duoc.mpazpro.viewmodel.LoginViewModel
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
class LoginViewModelTest {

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
    fun `cuando el correo es invalido no llama al repositorio y marca error`() = runTest(dispatcher) {
        val repoMock = mockk<UsuarioRepositorio>(relaxed = true)
        val viewModel = LoginViewModel(repoMock)

        viewModel.onCorreo("correo-invalido")
        viewModel.onClave("123456")
        viewModel.ingresar()
        advanceUntilIdle()

        assertFalse(viewModel.ui.value.ingreso)
        assertNotNull(viewModel.ui.value.correo.error)
        coVerify(exactly = 0) { repoMock.iniciarSesion(any(), any()) }
    }

    @Test
    fun `cuando las credenciales son validas ingreso pasa a true`() = runTest(dispatcher) {
        val repoMock = mockk<UsuarioRepositorio>()
        coEvery { repoMock.iniciarSesion("jpestudia@mpaz.cl", "123456") } returns true
        val viewModel = LoginViewModel(repoMock)

        viewModel.onCorreo("jpestudia@mpaz.cl")
        viewModel.onClave("123456")
        viewModel.ingresar()
        advanceUntilIdle()

        assertTrue(viewModel.ui.value.ingreso)
        assertNull(viewModel.ui.value.error)
        coVerify(exactly = 1) { repoMock.iniciarSesion("jpestudia@mpaz.cl", "123456") }
    }

    @Test
    fun `cuando el backend rechaza credenciales muestra mensaje de error`() = runTest(dispatcher) {
        val repoMock = mockk<UsuarioRepositorio>()
        coEvery { repoMock.iniciarSesion("jpestudia@mpaz.cl", "clave_mala") } returns false
        val viewModel = LoginViewModel(repoMock)

        viewModel.onCorreo("jpestudia@mpaz.cl")
        viewModel.onClave("clave_mala")
        viewModel.ingresar()
        advanceUntilIdle()

        assertFalse(viewModel.ui.value.ingreso)
        assertEquals("Correo o contraseña incorrectos", viewModel.ui.value.error)
    }
}