package com.example.cinetrack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cinetrack.ui.navigation.CineTrackNavigation
import com.example.cinetrack.ui.viewmodel.MovieViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Color(0xFFE50914),
                    background = Color(0xFF101014),
                    surface = Color(0xFF1C1C24)
                )
            ) {
                val movieViewModel: MovieViewModel = viewModel()

                CineTrackNavigation(
                    viewModel = movieViewModel
                )
            }
        }
    }
}