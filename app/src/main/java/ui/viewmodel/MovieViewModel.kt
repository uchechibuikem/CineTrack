package com.example.cinetrack.ui.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinetrack.data.repository.MovieRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MovieViewModel : ViewModel() {

    private val repository = MovieRepository()

    private val _uiState = MutableStateFlow(MovieUiState())

    val uiState = _uiState.asStateFlow()

    private var requestJob: Job? = null

    init {
        loadMovies()
    }

    fun loadMovies(category: String = "Popular") {
        requestJob?.cancel()

        requestJob = viewModelScope.launch {
            _uiState.update {
                it.copy(
                    isLoading = true,
                    error = null,
                    category = category,
                    searchQuery = ""
                )
            }

            try {
                val movies = if (category == "Trending") {
                    repository.getTrendingMovies()
                } else {
                    repository.getPopularMovies()
                }

                _uiState.update {
                    it.copy(
                        movies = movies,
                        isLoading = false
                    )
                }

                Log.d("CineTrack", "Loaded ${movies.size} movies")

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = "Unable to load movies. Please try again."
                    )
                }

                Log.e("CineTrack", "Failed to load movies", e)
            }
        }
    }

    fun searchMovies(query: String) {
        _uiState.update {
            it.copy(searchQuery = query)
        }

        if (query.isBlank()) {
            loadMovies(_uiState.value.category)
            return
        }

        requestJob?.cancel()

        requestJob = viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, error = null)
            }

            try {
                val movies = repository.searchMovies(query)

                _uiState.update {
                    it.copy(
                        movies = movies,
                        isLoading = false
                    )
                }

                Log.d("CineTrack", "Found ${movies.size} movies")

            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        error = "Movie search failed."
                    )
                }

                Log.e("CineTrack", "Search failed", e)
            }
        }
    }
}