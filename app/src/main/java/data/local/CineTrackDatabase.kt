package com.example.cinetrack.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [SavedMovie::class],
    version = 1,
    exportSchema = false
)
abstract class CineTrackDatabase : RoomDatabase() {

    abstract fun movieDao(): MovieDao

    companion object {

        @Volatile
        private var INSTANCE: CineTrackDatabase? = null

        fun getDatabase(context: Context): CineTrackDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CineTrackDatabase::class.java,
                    "cinetrack_database"
                ).build()

                INSTANCE = instance
                instance
            }
        }
    }
}