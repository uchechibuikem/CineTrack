package com.example.cinetrack.data.remote

import com.example.cinetrack.BuildConfig
import com.example.cinetrack.data.model.MovieResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieApiService {

    @GET("movie/popular")
    suspend fun getPopularMovies(
        @Query("api_key")
        apiKey: String = BuildConfig.TMDB_API_KEY
    ): MovieResponse

    @GET("trending/movie/week")
    suspend fun getTrendingMovies(
        @Query("api_key")
        apiKey: String = BuildConfig.TMDB_API_KEY
    ): MovieResponse

    @GET("search/movie")
    suspend fun searchMovies(
        @Query("query") query: String,
        @Query("api_key")
        apiKey: String = BuildConfig.TMDB_API_KEY
    ): MovieResponse
}