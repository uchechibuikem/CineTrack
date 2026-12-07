package com.example.cinetrack.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface MovieDao {

    @Query(
        "SELECT * FROM saved_movies WHERE isWatched = 0 ORDER BY savedAt DESC"
    )
    fun getWatchlist(): Flow<List<SavedMovie>>

    @Query(
        "SELECT * FROM saved_movies WHERE isWatched = 1 ORDER BY savedAt DESC"
    )
    fun getHistory(): Flow<List<SavedMovie>>

    @Query("SELECT * FROM saved_movies")
    fun getAllSavedMovies(): Flow<List<SavedMovie>>

    @Upsert
    suspend fun saveMovie(movie: SavedMovie)

    @Query("DELETE FROM saved_movies WHERE id = :movieId")
    suspend fun deleteMovie(movieId: Int)

    @Query("DELETE FROM saved_movies WHERE isWatched = 1")
    suspend fun clearHistory()
}