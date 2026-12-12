package cl.duoc.mpazpro.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AjustesDao {

    @Query("SELECT * FROM ajustes_usuario WHERE id = 1 LIMIT 1")
    fun observarAjustes(): Flow<AjustesEntity?>

    @Query("SELECT * FROM ajustes_usuario WHERE id = 1 LIMIT 1")
    suspend fun obtenerAjustes(): AjustesEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun guardarAjustes(ajustes: AjustesEntity)
}