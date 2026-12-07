package com.example.cinetrack.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.cinetrack.data.model.Movie

@Entity(tableName = "saved_movies")
data class SavedMovie(
    @PrimaryKey
    val id: Int,
    val title: String,
    val overview: String,
    val posterPath: String?,
    val backdropPath: String?,
    val releaseDate: String,
    val voteAverage: Double,
    val isWatched: Boolean = false,
    val savedAt: Long = System.currentTimeMillis()
) {
    fun toMovie(): Movie {
        return Movie(
            id = id,
            title = title,
            overview = overview,
            posterPath = posterPath,
            backdropPath = backdropPath,
            releaseDate = releaseDate,
            voteAverage = voteAverage
        )
    }

    companion object {
        fun fromMovie(
            movie: Movie,
            isWatched: Boolean = false
        ): SavedMovie {
            return SavedMovie(
                id = movie.id,
                title = movie.title,
                overview = movie.overview.orEmpty(),
                posterPath = movie.posterPath,
                backdropPath = movie.backdropPath,
                releaseDate = movie.releaseDate.orEmpty(),
                voteAverage = movie.voteAverage,
                isWatched = isWatched
            )
        }
    }
}