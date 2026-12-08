package com.example.cinetrack.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinetrack.data.local.SettingsDataStore
import com.example.cinetrack.data.local.UserSettings
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SettingsViewModel(application: Application) :
    AndroidViewModel(application) {

    private val dataStore = SettingsDataStore(application)

    val settings = dataStore.settings.stateIn(
        viewModelScope,
        SharingStarted.Eagerly,
        UserSettings()
    )

    fun setDefaultCategory(category: String) {
        viewModelScope.launch {
            dataStore.setDefaultCategory(category)
            Log.d("CineTrack", "Default category: $category")
        }
    }

    fun setShowRatings(enabled: Boolean) {
        viewModelScope.launch {
            dataStore.setShowRatings(enabled)
            Log.d("CineTrack", "Show ratings: $enabled")
        }
    }

    fun resetSettings() {
        viewModelScope.launch {
            dataStore.resetSettings()
            Log.d("CineTrack", "Settings reset")
        }
    }
}