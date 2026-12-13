package cl.duoc.mpazpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.mpazpro.data.MedallasRepositorio
import cl.duoc.mpazpro.data.remote.MedallaDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MedallasUiState(
    val medallas: List<MedallaDto> = emptyList(),
    val cargando: Boolean = false
)

class MedallasViewModel(private val repo: MedallasRepositorio) : ViewModel() {
    private val _ui = MutableStateFlow(MedallasUiState())
    val ui: StateFlow<MedallasUiState> = _ui.asStateFlow()

    fun cargar(idUser: Int) {
        viewModelScope.launch {
            _ui.value = _ui.value.copy(cargando = true)
            _ui.value = MedallasUiState(medallas = repo.obtener(idUser))
        }
    }
}
