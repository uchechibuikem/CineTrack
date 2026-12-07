package com.example.cinetrack.data.repository

import com.example.cinetrack.data.model.Movie
import com.example.cinetrack.data.remote.RetrofitClient

class MovieRepository {

    private val api = RetrofitClient.api

    suspend fun getPopularMovies(): List<Movie> {
        return api.getPopularMovies().results
    }

    suspend fun getTrendingMovies(): List<Movie> {
        return api.getTrendingMovies().results
    }

    suspend fun searchMovies(query: String): List<Movie> {
        return api.searchMovies(query).results
    }
}