package com.example.cinetrack.ui.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel as composeViewModel
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.cinetrack.ui.screens.DiscoverScreen
import com.example.cinetrack.ui.screens.MovieDetailsScreen
import com.example.cinetrack.ui.screens.PlaceholderScreen
import com.example.cinetrack.ui.screens.SavedMoviesScreen
import com.example.cinetrack.ui.viewmodel.MovieViewModel
import com.example.cinetrack.ui.viewmodel.SavedMovieViewModel
import com.example.cinetrack.ui.screens.SettingsScreen
import com.example.cinetrack.ui.viewmodel.SettingsViewModel

data class NavigationItem(
    val title: String,
    val route: String,
    val symbol: String
)

@Composable
fun CineTrackNavigation(viewModel: MovieViewModel) {

    val savedViewModel = composeViewModel<SavedMovieViewModel>()

    val settingsViewModel = composeViewModel<SettingsViewModel>()

    val settings by
    settingsViewModel.settings.collectAsStateWithLifecycle()

    LaunchedEffect(settings.defaultCategory) {
        viewModel.loadMovies(settings.defaultCategory)
    }

    val navController = rememberNavController()

    val backStackEntry by
    navController.currentBackStackEntryAsState()

    val currentRoute = backStackEntry?.destination?.route

    val state by viewModel.uiState.collectAsStateWithLifecycle()

    val watchlist by
    savedViewModel.watchlist.collectAsStateWithLifecycle()

    val history by
    savedViewModel.history.collectAsStateWithLifecycle()

    val savedMovies by
    savedViewModel.savedMovies.collectAsStateWithLifecycle()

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
            modifier = Modifier.padding(paddingValues),
            enterTransition = {
                fadeIn(animationSpec = tween(300)) +
                        slideInHorizontally(
                            initialOffsetX = { it / 5 },
                            animationSpec = tween(300)
                        )
            },
            exitTransition = {
                fadeOut(animationSpec = tween(200))
            },
            popEnterTransition = {
                fadeIn(animationSpec = tween(300))
            },
            popExitTransition = {
                fadeOut(animationSpec = tween(200)) +
                        slideOutHorizontally(
                            targetOffsetX = { it / 5 },
                            animationSpec = tween(300)
                        )
            }
        ) {

            composable("discover") {
                DiscoverScreen(
                    viewModel = viewModel,
                    showRatings = settings.showRatings,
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

                val savedMovie = savedMovies.find {
                    it.id == movieId
                }

                val movie = state.movies.find {
                    it.id == movieId
                } ?: savedMovie?.toMovie()

                if (movie != null) {
                    MovieDetailsScreen(
                        movie = movie,
                        onBack = {
                            navController.popBackStack()
                        },
                        isSaved = savedMovie != null,
                        isWatched = savedMovie?.isWatched == true,
                        onAddToWatchlist = {
                            savedViewModel.addToWatchlist(movie)
                        },
                        onMarkWatched = {
                            savedViewModel.markAsWatched(movie)
                        },
                        onRemove = {
                            savedViewModel.removeMovie(movie.id)
                            navController.popBackStack()
                        }
                    )
                } else {
                    Column {
                        TextButton(
                            onClick = {
                                navController.popBackStack()
                            }
                        ) {
                            Text("← Back")
                        }

                        PlaceholderScreen(
                            title = "Movie unavailable",
                            description = "Return and select another movie."
                        )
                    }
                }
            }

            composable("watchlist") {
                SavedMoviesScreen(
                    title = "My Watchlist",
                    movies = watchlist,
                    isHistory = false,
                    onMovieClick = { movie ->
                        navController.navigate("details/${movie.id}")
                    },
                    onMarkWatched = { movie ->
                        savedViewModel.markAsWatched(movie)
                    },
                    onRemove = { movieId ->
                        savedViewModel.removeMovie(movieId)
                    }
                )
            }

            composable("history") {
                SavedMoviesScreen(
                    title = "Viewing History",
                    movies = history,
                    isHistory = true,
                    onMovieClick = { movie ->
                        navController.navigate("details/${movie.id}")
                    },
                    onMarkWatched = {},
                    onRemove = { movieId ->
                        savedViewModel.removeMovie(movieId)
                    },
                    onClearHistory = {
                        savedViewModel.clearHistory()
                    }
                )
            }

            composable("settings") {
                SettingsScreen(viewModel = settingsViewModel)
            }
        }
    }
}