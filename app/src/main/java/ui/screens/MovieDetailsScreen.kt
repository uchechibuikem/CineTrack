package com.example.cinetrack.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.cinetrack.data.model.Movie

@Composable
fun MovieDetailsScreen(
    movie: Movie,
    onBack: () -> Unit,
    isSaved: Boolean,
    isWatched: Boolean,
    onAddToWatchlist: () -> Unit,
    onMarkWatched: () -> Unit,
    onRemove: () -> Unit
) {
    val accent = Color(0xFFE50914)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF101014))
            .verticalScroll(rememberScrollState())
            .padding(16.dp)
    ) {
        TextButton(onClick = onBack) {
            Text("← Back", color = Color.White)
        }

        AsyncImage(
            model = movie.backdropUrl ?: movie.posterUrl,
            contentDescription = movie.title,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp)
                .clip(RoundedCornerShape(16.dp))
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = movie.title,
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        Spacer(modifier = Modifier.height(12.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = "★ ${String.format("%.1f", movie.voteAverage)}",
                color = Color(0xFFFFC107),
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )

            Text(
                text = movie.releaseDate.orEmpty().take(4),
                color = Color.LightGray,
                fontSize = 18.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                if (isSaved && !isWatched) {
                    onRemove()
                } else {
                    onAddToWatchlist()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = accent,
                contentColor = Color.White
            )
        ) {
            Text(
                if (isSaved && !isWatched)
                    "Remove from Watchlist"
                else if (isWatched)
                    "Move to Watchlist"
                else
                    "Add to Watchlist"
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedButton(
            onClick = onMarkWatched,
            enabled = !isWatched,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (isWatched)
                    "Already Watched"
                else
                    "Mark as Watched"
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Overview",
            color = accent,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = movie.overview.orEmpty()
                .ifBlank { "No description available." },
            color = Color.LightGray,
            fontSize = 16.sp,
            lineHeight = 24.sp
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Release Date",
            color = Color.White,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = movie.releaseDate.orEmpty()
                .ifBlank { "Unknown" },
            color = Color.LightGray
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}