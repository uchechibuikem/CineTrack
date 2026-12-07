package com.example.cinetrack.ui.navigation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.NavType
import androidx.navigation.navArgument
import com.example.cinetrack.ui.screens.DiscoverScreen
import com.example.cinetrack.ui.screens.MovieDetailsScreen
import com.example.cinetrack.ui.screens.PlaceholderScreen
import com.example.cinetrack.ui.viewmodel.MovieViewModel

data class NavigationItem(
    val title: String,
    val route: String,
    val symbol: String
)

@Composable
fun CineTrackNavigation(viewModel: MovieViewModel) {

    val navController = rememberNavController()

    val backStackEntry by
    navController.currentBackStackEntryAsState()

    val currentRoute = backStackEntry?.destination?.route

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val navigationItems = listOf(
        NavigationItem("Discover", "discover", "⌕"),
        NavigationItem("Watchlist", "watchlist", "♡"),
        NavigationItem("History", "history", "◷"),
        NavigationItem("Settings", "settings", "⚙")
    )

    Scaffold(
        containerColor = Color(0xFF101014),
        bottomBar = {
            if (navigationItems.any { it.route == currentRoute }) {
                NavigationBar(
                    containerColor = Color(0xFF1C1C24)
                ) {
                    navigationItems.forEach { item ->

                        NavigationBarItem(
                            selected = currentRoute == item.route,

                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo("discover") {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },

                            icon = {
                                Text(item.symbol)
                            },

                            label = {
                                Text(item.title)
                            },

                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Color.White,
                                selectedTextColor = Color(0xFFE50914),
                                indicatorColor = Color(0xFFE50914),
                                unselectedIconColor = Color.Gray,
                                unselectedTextColor = Color.Gray
                            )
                        )
                    }
                }
            }
        }
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = "discover",
            modifier = Modifier.padding(paddingValues)
        ) {

            composable("discover") {
                DiscoverScreen(
                    viewModel = viewModel,
                    onMovieClick = { movie ->
                        navController.navigate("details/${movie.id}")
                    }
                )
            }

            composable(
                route = "details/{movieId}",
                arguments = listOf(
                    navArgument("movieId") {
                        type = NavType.IntType
                    }
                )
            ) { entry ->

                val movieId = entry.arguments?.getInt("movieId")

                val movie = state.movies.find {
                    it.id == movieId
                }

                if (movie != null) {
                    MovieDetailsScreen(
                        movie = movie,
                        onBack = {
                            navController.popBackStack()
                        }
                    )
                } else {
                    PlaceholderScreen(
                        title = "Movie unavailable",
                        description = "Return to Discover and select a movie."
                    )
                }
            }

            composable("watchlist") {
                PlaceholderScreen(
                    title = "My Watchlist",
                    description = "Your saved movies will appear here."
                )
            }

            composable("history") {
                PlaceholderScreen(
                    title = "Viewing History",
                    description = "Your watched movies will appear here."
                )
            }

            composable("settings") {
                PlaceholderScreen(
                    title = "Settings",
                    description = "Personalise your CineTrack experience."
                )
            }
        }
    }
}