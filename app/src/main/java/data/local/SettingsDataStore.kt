package com.example.cinetrack.data.local

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.catch
import java.io.IOException

private val Context.settingsDataStore by preferencesDataStore(
    name = "cinetrack_settings"
)

data class UserSettings(
    val defaultCategory: String = "Popular",
    val showRatings: Boolean = true
)

class SettingsDataStore(private val context: Context) {

    private companion object {
        val DEFAULT_CATEGORY = stringPreferencesKey("default_category")
        val SHOW_RATINGS = booleanPreferencesKey("show_ratings")
    }

    val settings = context.settingsDataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            UserSettings(
                defaultCategory =
                    preferences[DEFAULT_CATEGORY] ?: "Popular",
                showRatings =
                    preferences[SHOW_RATINGS] ?: true
            )
        }

    suspend fun setDefaultCategory(category: String) {
        context.settingsDataStore.edit { preferences ->
            preferences[DEFAULT_CATEGORY] = category
        }
    }

    suspend fun setShowRatings(enabled: Boolean) {
        context.settingsDataStore.edit { preferences ->
            preferences[SHOW_RATINGS] = enabled
        }
    }

    suspend fun resetSettings() {
        context.settingsDataStore.edit { preferences ->
            preferences.clear()
        }
    }
}