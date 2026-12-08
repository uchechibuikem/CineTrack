package com.example.cinetrack.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinetrack.data.local.CineTrackDatabase
import com.example.cinetrack.data.local.SavedMovie
import com.example.cinetrack.data.model.Movie
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SavedMovieViewModel(application: Application) :
    AndroidViewModel(application) {

    private val dao = CineTrackDatabase
        .getDatabase(application)
        .movieDao()

    val watchlist: StateFlow<List<SavedMovie>> =
        dao.getWatchlist().stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    val history: StateFlow<List<SavedMovie>> =
        dao.getHistory().stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    val savedMovies: StateFlow<List<SavedMovie>> =
        dao.getAllSavedMovies().stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    fun addToWatchlist(movie: Movie) {
        viewModelScope.launch {
            dao.saveMovie(SavedMovie.fromMovie(movie))
            Log.d("CineTrack", "Added to watchlist: ${movie.title}")
        }
    }

    fun markAsWatched(movie: Movie) {
        viewModelScope.launch {
            dao.saveMovie(SavedMovie.fromMovie(movie, true))
            Log.d("CineTrack", "Marked as watched: ${movie.title}")
        }
    }

    fun removeMovie(movieId: Int) {
        viewModelScope.launch {
            dao.deleteMovie(movieId)
            Log.d("CineTrack", "Removed movie: $movieId")
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            dao.clearHistory()
            Log.d("CineTrack", "Viewing history cleared")
        }
    }
}