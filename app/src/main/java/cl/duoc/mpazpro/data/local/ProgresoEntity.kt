package cl.duoc.mpazpro.data.local

import androidx.room.Entity
@Entity(tableName = "progreso_leccion", primaryKeys = ["usuarioId", "materia", "numero"])
data class ProgresoEntity(
    val usuarioId: String,
    val materia: String,
    val numero: Int
)
