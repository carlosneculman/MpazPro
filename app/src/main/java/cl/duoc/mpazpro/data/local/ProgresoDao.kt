package cl.duoc.mpazpro.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgresoDao {

    @Query("SELECT numero FROM progreso_leccion WHERE usuarioId = :usuarioId AND materia = :materia")
    fun observarCompletadas(usuarioId: String, materia: String): Flow<List<Int>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun marcarCompletada(progreso: ProgresoEntity)

    @Query("DELETE FROM progreso_leccion WHERE usuarioId = :usuarioId")
    suspend fun eliminarDeUsuario(usuarioId: String)
}
