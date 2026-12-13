package cl.duoc.mpazpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.mpazpro.data.UsuarioRepositorio
import cl.duoc.mpazpro.domain.Contenido
import cl.duoc.mpazpro.domain.Leccion
import cl.duoc.mpazpro.domain.Materia
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class MateriaUiState(
    val lecciones: List<Leccion> = emptyList(),
    val recienDesbloqueada: Int? = null
)

class MateriaViewModel(private val repo: UsuarioRepositorio) : ViewModel() {
    private val _ui = MutableStateFlow(MateriaUiState())
    val ui: StateFlow<MateriaUiState> = _ui.asStateFlow()

    private var observacion: Job? = null

    val porcentajes: StateFlow<Map<Materia, Int>> by lazy {
        combine(
            Materia.entries.map { materia ->
                repo.observarLecciones(materia).map { materia to Contenido.calcularProgreso(it) }
            }
        ) { it.toMap() }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyMap())
    }

    fun cargar(materia: Materia) {
        observacion?.cancel()
        observacion = viewModelScope.launch {
            repo.observarLecciones(materia).collect { lecciones ->
                _ui.value = MateriaUiState(lecciones, repo.recienDesbloqueada(materia))
            }
        }
    }

    fun animacionTerminada(materia: Materia) {
        repo.limpiarRecienDesbloqueada(materia)
        _ui.update { it.copy(recienDesbloqueada = null) }
    }
}
