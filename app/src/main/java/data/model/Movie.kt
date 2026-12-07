package com.example.cinetrack.data.model

import com.google.gson.annotations.SerializedName

data class Movie(
    val id: Int,
    val title: String,
    val overview: String,

    @SerializedName("poster_path")
    val posterPath: String?,

    @SerializedName("backdrop_path")
    val backdropPath: String?,

    @SerializedName("release_date")
    val releaseDate: String,

    @SerializedName("vote_average")
    val voteAverage: Double
) {
    val posterUrl: String?
        get() = posterPath?.let {
            "https://image.tmdb.org/t/p/w500$it"
        }

    val backdropUrl: String?
        get() = backdropPath?.let {
            "https://image.tmdb.org/t/p/w780$it"
        }
}