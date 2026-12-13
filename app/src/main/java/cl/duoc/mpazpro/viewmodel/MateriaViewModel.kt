package cl.duoc.mpazpro.viewmodel

import androidx.lifecycle.ViewModel
import cl.duoc.mpazpro.data.UsuarioRepositorio
import cl.duoc.mpazpro.domain.Contenido
import cl.duoc.mpazpro.domain.Leccion
import cl.duoc.mpazpro.domain.Materia
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class MateriaUiState(
    val lecciones: List<Leccion> = emptyList(),
    val recienDesbloqueada: Int? = null
)

class MateriaViewModel(private val repo: UsuarioRepositorio) : ViewModel() {
    private val _ui = MutableStateFlow(MateriaUiState())
    val ui: StateFlow<MateriaUiState> = _ui.asStateFlow()

    fun cargar(materia: Materia) {
        _ui.value = MateriaUiState(repo.leccionesDe(materia), repo.recienDesbloqueada(materia))
    }

    fun porcentaje(materia: Materia): Int = Contenido.calcularProgreso(repo.leccionesDe(materia))

    fun animacionTerminada(materia: Materia) {
        repo.limpiarRecienDesbloqueada(materia)
        _ui.update { it.copy(recienDesbloqueada = null) }
    }
}
