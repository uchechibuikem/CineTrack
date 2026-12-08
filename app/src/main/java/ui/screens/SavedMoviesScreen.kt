package com.example.cinetrack.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cinetrack.data.local.SavedMovie
import com.example.cinetrack.data.model.Movie
import com.example.cinetrack.ui.components.MovieCard

@Composable
fun SavedMoviesScreen(
    title: String,
    movies: List<SavedMovie>,
    isHistory: Boolean,
    onMovieClick: (Movie) -> Unit,
    onMarkWatched: (Movie) -> Unit,
    onRemove: (Int) -> Unit,
    onClearHistory: () -> Unit = {}
) {
    var showDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF101014))
            .padding(16.dp)
    ) {
        Text(
            text = title,
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 28.sp
        )

        Text(
            text = "${movies.size} movies",
            color = Color.Gray
        )

        if (isHistory && movies.isNotEmpty()) {
            TextButton(
                onClick = { showDialog = true }
            ) {
                Text("Clear History")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (movies.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (isHistory)
                        "No watched movies yet."
                    else
                        "Your watchlist is empty.",
                    color = Color.LightGray
                )
            }
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(movies, key = { it.id }) { savedMovie ->

                    val movie = savedMovie.toMovie()

                    Column(
                        modifier = Modifier.animateItem()
                    ) {
                        MovieCard(
                            movie = movie,
                            onClick = { onMovieClick(movie) }
                        )

                        Row(
                            horizontalArrangement =
                                Arrangement.spacedBy(8.dp)
                        ) {
                            if (!isHistory) {
                                Button(
                                    onClick = {
                                        onMarkWatched(movie)
                                    }
                                ) {
                                    Text("Mark Watched")
                                }
                            }

                            OutlinedButton(
                                onClick = {
                                    onRemove(movie.id)
                                }
                            ) {
                                Text("Remove")
                            }
                        }
                    }
                }
            }
        }
    }

    if (showDialog) {
        AlertDialog(
            onDismissRequest = { showDialog = false },
            title = { Text("Clear viewing history?") },
            text = {
                Text("This will remove all your watched movies.")
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        onClearHistory()
                        showDialog = false
                    }
                ) {
                    Text("Clear")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { showDialog = false }
                ) {
                    Text("Cancel")
                }
            }
        )
    }
}