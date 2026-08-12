package com.niru.gymconcierge.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters

class Converters {
    @TypeConverter fun toStatus(v: String): ItemStatus = ItemStatus.valueOf(v)
    @TypeConverter fun fromStatus(s: ItemStatus): String = s.name
}

@Database(
    entities = [SessionEntity::class, ExerciseLogEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun sessionDao(): SessionDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun get(context: Context): AppDatabase = INSTANCE ?: synchronized(this) {
            INSTANCE ?: Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "gym-concierge.db"
            ).build().also { INSTANCE = it }
        }
    }
}
