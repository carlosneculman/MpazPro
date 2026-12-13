package cl.duoc.mpazpro.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [AjustesEntity::class, ProgresoEntity::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun ajustesDao(): AjustesDao
    abstract fun progresoDao(): ProgresoDao

    companion object {
        private val MIGRACION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `progreso_leccion` (" +
                            "`usuarioId` TEXT NOT NULL, `materia` TEXT NOT NULL, `numero` INTEGER NOT NULL, " +
                            "PRIMARY KEY(`usuarioId`, `materia`, `numero`))"
                )
            }
        }

        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "mpazpro_local.db"
                )
                    .addMigrations(MIGRACION_1_2)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}