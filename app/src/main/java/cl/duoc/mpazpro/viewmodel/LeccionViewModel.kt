package cl.duoc.mpazpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.duoc.mpazpro.data.MedallasRepositorio
import cl.duoc.mpazpro.data.UsuarioRepositorio
import cl.duoc.mpazpro.domain.Leccion
import cl.duoc.mpazpro.domain.Materia
import cl.duoc.mpazpro.domain.Validaciones
import cl.duoc.mpazpro.model.Pokemon
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LeccionUiState(
    val cargada: Boolean = false,
    val leccion: Leccion? = null,
    val respuesta: Int? = null,
    val esCorrecta: Boolean = false,
    val enviando: Boolean = false,
    val medalla: Pokemon? = null
)

class LeccionViewModel(
    private val repo: UsuarioRepositorio,
    private val medallas: MedallasRepositorio
) : ViewModel() {
    private val _ui = MutableStateFlow(LeccionUiState())
    val ui: StateFlow<LeccionUiState> = _ui.asStateFlow()

    private var materia: Materia? = null

    fun cargar(materia: Materia, idLeccion: String) {
        // Al rotar la pantalla se conserva la respuesta elegida.
        if (this.materia == materia && _ui.value.leccion?.numero.toString() == idLeccion) return
        this.materia = materia
        viewModelScope.launch {
            val leccion = repo.observarLecciones(materia).first().find { it.numero.toString() == idLeccion }
            _ui.value = LeccionUiState(cargada = true, leccion = leccion)
        }
    }

    fun responder(opcion: Int) {
        val leccion = _ui.value.leccion ?: return
        val letra = if (opcion == 1) "A" else "B"
        _ui.update {
            it.copy(
                respuesta = opcion,
                esCorrecta = Validaciones.esRespuestaCorrecta(letra, leccion.respuestaCorrecta)
            )
        }
    }

    fun reintentar() {
        _ui.update { it.copy(respuesta = null, esCorrecta = false) }
    }

    fun completar(idUser: Int) {
        val estado = _ui.value
        val leccion = estado.leccion ?: return
        val materiaActual = materia ?: return
        if (!estado.esCorrecta || estado.enviando) return

        _ui.update { it.copy(enviando = true) }
        viewModelScope.launch {
            repo.completarLeccion(materiaActual, leccion.numero)
            val pokemon = medallas.otorgar(idUser, materiaActual.name, leccion.numero)
            _ui.update { it.copy(enviando = false, medalla = pokemon) }
        }
    }

    fun cerrarMedalla() {
        _ui.update { it.copy(medalla = null) }
    }
}
