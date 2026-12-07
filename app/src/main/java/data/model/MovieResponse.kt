package com.example.cinetrack.data.model

data class MovieResponse(
    val page: Int,
    val results: List<Movie>
)