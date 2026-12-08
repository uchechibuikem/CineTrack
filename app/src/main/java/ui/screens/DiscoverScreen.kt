package com.example.cinetrack.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.cinetrack.data.model.Movie
import com.example.cinetrack.ui.components.MovieCard
import com.example.cinetrack.ui.viewmodel.MovieViewModel

@Composable
fun DiscoverScreen(
    viewModel: MovieViewModel,
    onMovieClick: (Movie) -> Unit = {},
    showRatings: Boolean = true
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val background = Color(0xFF101014)
    val accent = Color(0xFFE50914)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(background)
            .safeDrawingPadding()
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "CineTrack",
            color = accent,
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Text(
            text = "Your next favourite movie awaits.",
            color = Color.LightGray,
            fontSize = 14.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(
            value = state.searchQuery,
            onValueChange = {
                viewModel.searchMovies(it)
            },
            placeholder = {
                Text("Search movies...")
            },
            singleLine = true,
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Color.White,
                unfocusedTextColor = Color.White,
                focusedBorderColor = accent,
                unfocusedBorderColor = Color.DarkGray,
                cursorColor = accent,
                focusedPlaceholderColor = Color.Gray,
                unfocusedPlaceholderColor = Color.Gray
            )
        )

        Spacer(modifier = Modifier.height(16.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            listOf("Popular", "Trending").forEach { category ->

                val buttonColor by animateColorAsState(
                    targetValue = if (state.category == category)
                        accent
                    else
                        Color(0xFF252530),
                    animationSpec = tween(300),
                    label = "CategoryColor"
                )

                Button(
                    onClick = {
                        viewModel.loadMovies(category)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = buttonColor,
                        contentColor = Color.White
                    )
                ) {
                    Text(category)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = if (state.searchQuery.isNotBlank()) {
                "Search Results"
            } else {
                "${state.category} Movies"
            },
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        when {
            state.isLoading -> {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = accent)
                }
            }

            state.error != null -> {
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = state.error.orEmpty(),
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Button(
                        onClick = {
                            if (state.searchQuery.isNotBlank()) {
                                viewModel.searchMovies(state.searchQuery)
                            } else {
                                viewModel.loadMovies(state.category)
                            }
                        },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = accent
                        )
                    ) {
                        Text("Retry")
                    }
                }
            }

            state.movies.isEmpty() -> {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No movies found.",
                        color = Color.LightGray
                    )
                }
            }

            else -> {
                BoxWithConstraints(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                ) {
                    val columns = when {
                        maxWidth >= 840.dp -> 3
                        maxWidth >= 600.dp -> 2
                        else -> 1
                    }

                    if (columns == 1) {
                        LazyColumn(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement =
                                Arrangement.spacedBy(12.dp),
                            contentPadding =
                                PaddingValues(bottom = 16.dp)
                        ) {
                            items(
                                items = state.movies,
                                key = { it.id }
                            ) { movie ->
                                MovieCard(
                                    movie = movie,
                                    onClick = {
                                        onMovieClick(movie)
                                    },
                                    showRatings = showRatings
                                )
                            }
                        }
                    } else {
                        LazyVerticalGrid(
                            columns = GridCells.Fixed(columns),
                            modifier = Modifier.fillMaxSize(),
                            horizontalArrangement =
                                Arrangement.spacedBy(12.dp),
                            verticalArrangement =
                                Arrangement.spacedBy(12.dp),
                            contentPadding =
                                PaddingValues(bottom = 16.dp)
                        ) {
                            items(
                                items = state.movies,
                                key = { it.id }
                            ) { movie ->
                                MovieCard(
                                    movie = movie,
                                    onClick = {
                                        onMovieClick(movie)
                                    },
                                    showRatings = showRatings
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}