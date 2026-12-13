package cl.duoc.mpazpro.data

import cl.duoc.mpazpro.data.remote.ApiService
import cl.duoc.mpazpro.data.remote.MedallaDto
import cl.duoc.mpazpro.data.remote.RetrofitClient
import cl.duoc.mpazpro.model.Pokemon

/** Une PokeAPI (de dónde sale la medalla) con nuestro backend (dónde se guarda). */
class MedallasRepositorio(
    private val pokemonRepo: PokemonRepository,
    private val api: ApiService = RetrofitClient.api
) {
    suspend fun otorgar(idUser: Int, materia: String, numeroLeccion: Int): Pokemon {
        val pokemon = pokemonRepo.obtenerPokemonAleatorio()
        try {
            api.desbloquearMedalla(
                MedallaDto(
                    id_user = idUser,
                    materia = materia,
                    numero_leccion = numeroLeccion,
                    id_pokemon = pokemon.id ?: 25,
                    nombre_pokemon = pokemon.nombreFormateado
                )
            )
        } catch (_: Exception) {
            // Sin conexión o respuesta inesperada: la recompensa se muestra igual.
        }
        return pokemon
    }

    suspend fun obtener(idUser: Int): List<MedallaDto> = try {
        api.obtenerMedallas(idUser).body().orEmpty()
    } catch (_: Exception) {
        emptyList()
    }
}
