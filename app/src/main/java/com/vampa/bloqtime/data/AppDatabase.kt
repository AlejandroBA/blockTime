package com.vampa.bloqtime.data

import android.content.Context
import androidx.room.*
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Entity(tableName = "actividades")
data class ActividadEntity(
    @PrimaryKey val id: String,
    val json: String
)

@Entity(tableName = "dias")
data class DiaEntity(
    @PrimaryKey val fecha: String,
    val json: String
)

@Entity(tableName = "registro")
data class RegistroEntity(
    @PrimaryKey val ts: Long,
    val json: String
)

@Entity(tableName = "dia_presets")
data class DiaPresetEntity(
    @PrimaryKey val id: String,
    val nombre: String,
    val json: String
)

@Entity(tableName = "franjas")
data class FranjaEntity(
    @PrimaryKey val id: String,
    val nombre: String,
    val wStart: Int,
    val wEnd: Int,
    val json: String
)

@Dao
interface ActividadDao {
    @Query("SELECT json FROM actividades")
    suspend fun getAll(): List<String>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(entities: List<ActividadEntity>)

    @Query("DELETE FROM actividades")
    suspend fun deleteAll()
}

@Dao
interface DiaDao {
    @Query("SELECT json FROM dias WHERE fecha = :fecha")
    suspend fun get(fecha: String): String?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: DiaEntity)
}

@Dao
interface RegistroDao {
    @Query("SELECT json FROM registro ORDER BY ts ASC")
    suspend fun getAll(): List<String>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(entities: List<RegistroEntity>)

    @Query("DELETE FROM registro")
    suspend fun deleteAll()
}

@Dao
interface DiaPresetDao {
    @Query("SELECT * FROM dia_presets ORDER BY nombre ASC")
    suspend fun getAll(): List<DiaPresetEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: DiaPresetEntity)

    @Query("DELETE FROM dia_presets WHERE id = :id")
    suspend fun delete(id: String)
}

@Dao
interface FranjaDao {
    @Query("SELECT * FROM franjas ORDER BY nombre ASC")
    suspend fun getAll(): List<FranjaEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: FranjaEntity)

    @Query("DELETE FROM franjas WHERE id = :id")
    suspend fun delete(id: String)
}

val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL("CREATE TABLE IF NOT EXISTS dia_presets (id TEXT NOT NULL PRIMARY KEY, nombre TEXT NOT NULL, json TEXT NOT NULL)")
        database.execSQL("CREATE TABLE IF NOT EXISTS franjas_presets (id TEXT NOT NULL PRIMARY KEY, nombre TEXT NOT NULL, json TEXT NOT NULL)")
    }
}

@Entity(tableName = "rutina_presets")
data class RutinaPresetEntity(
    @PrimaryKey val id: String,
    val nombre: String,
    val json: String
)

@Dao
interface RutinaPresetDao {
    @Query("SELECT * FROM rutina_presets ORDER BY nombre ASC")
    suspend fun getAll(): List<RutinaPresetEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: RutinaPresetEntity)

    @Query("DELETE FROM rutina_presets WHERE id = :id")
    suspend fun delete(id: String)
}

val MIGRATION_2_3 = object : Migration(2, 3) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL("DROP TABLE IF EXISTS franjas_presets")
        database.execSQL("CREATE TABLE IF NOT EXISTS franjas (id TEXT NOT NULL PRIMARY KEY, nombre TEXT NOT NULL, wStart INTEGER NOT NULL, wEnd INTEGER NOT NULL, json TEXT NOT NULL)")
    }
}

val MIGRATION_3_4 = object : Migration(3, 4) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL("CREATE TABLE IF NOT EXISTS rutina_presets (id TEXT NOT NULL PRIMARY KEY, nombre TEXT NOT NULL, json TEXT NOT NULL)")
    }
}

@Database(
    entities = [ActividadEntity::class, DiaEntity::class, RegistroEntity::class,
                DiaPresetEntity::class, FranjaEntity::class, RutinaPresetEntity::class],
    version = 4,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun actividadDao(): ActividadDao
    abstract fun diaDao(): DiaDao
    abstract fun registroDao(): RegistroDao
    abstract fun diaPresetDao(): DiaPresetDao
    abstract fun franjaDao(): FranjaDao
    abstract fun rutinaPresetDao(): RutinaPresetDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun get(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "bloqtime.db"
                ).addMigrations(MIGRATION_1_2, MIGRATION_2_3, MIGRATION_3_4).build().also { INSTANCE = it }
            }
    }
}
