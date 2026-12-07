package com.example.cinetrack.ui.viewmodel

import com.example.cinetrack.data.model.Movie

data class MovieUiState(
    val movies: List<Movie> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null,
    val searchQuery: String = "",
    val category: String = "Popular"
)