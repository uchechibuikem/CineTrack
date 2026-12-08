
# CineTrack

CineTrack is a native Android movie discovery and tracking application developed using Kotlin and Jetpack Compose.

The application allows users to discover popular and trending movies, search for specific titles, explore movie information, maintain a personal watchlist and track their viewing history.

## Developer

- **Name:** Uche Chibuikem
- **Module:** Mobile Integration
- **Assessment:** CA3
- **GitHub:** https://github.com/uchechibuikem/CineTrack

## Features

- Discover popular and trending movies.
- Search for movies using the TMDB API.
- View movie posters, ratings, release dates and descriptions.
- Add and remove movies from a personal watchlist.
- Mark movies as watched.
- Maintain and clear viewing history.
- Store movies locally using Room Database.
- Personalise the default movie category.
- Enable or disable movie ratings.
- Persist user preferences using Jetpack DataStore.
- Smooth navigation and interface animations.
- Adaptive layouts for different screen sizes.
- Loading indicators, error handling and retry functionality.

## Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Application development |
| Jetpack Compose | Declarative user interface |
| Material Design 3 | Interface styling |
| Retrofit | REST API communication |
| TMDB API | Movie information |
| Coil | Remote image loading |
| Room | Local database storage |
| DataStore | Persistent user preferences |
| ViewModel | UI state management |
| StateFlow | Reactive state updates |
| Navigation Compose | Screen navigation |
| Kotlin Coroutines | Asynchronous operations |
| Git and GitHub | Version control |

## Application Architecture

CineTrack follows an MVVM-inspired architecture that separates the user interface, application logic and data management.

The project is organised into the following packages:

- `data.model` — Movie data models.
- `data.remote` — Retrofit API services.
- `data.repository` — Remote data access.
- `data.local` — Room Database and DataStore.
- `ui.components` — Reusable composable components.
- `ui.screens` — Application screens.
- `ui.viewmodel` — UI state and application logic.
- `ui.navigation` — Navigation configuration.
- `ui.theme` — Application styling.

## Application Screens

### Discover

Displays popular and trending movies retrieved from TMDB. Users can search for movies and select individual titles.

### Movie Details

Displays detailed movie information and allows users to add movies to their watchlist or mark them as watched.

### Watchlist

Displays movies saved for future viewing. Movies can be removed or marked as watched.

### History

Displays previously watched movies. Users can remove individual movies or clear their viewing history.

### Settings

Allows users to personalise their default movie category, control rating visibility and reset preferences.

## Mobile Integration Concepts

The application demonstrates the following concepts:

1. Composable functions
2. Android logging
3. LazyColumn and Cards
4. Material Design
5. Architecture Components
6. Navigation
7. Retrofit API integration
8. Coil image loading
9. Room Database
10. Jetpack DataStore
11. Jetpack Compose animations
12. Adaptive screen layouts

## Installation

### Requirements

- Android Studio
- Android SDK
- Android emulator or physical Android device
- TMDB API key
- Internet connection

### Setup

1. Clone the repository:

   ```bash
   git clone https://github.com/uchechibuikem/CineTrack.git
   ```

2. Open the project in Android Studio.

3. Obtain an API key from https://www.themoviedb.org/

4. Create a file named `secrets.properties` in the project root.

5. Add your API key:

   ```properties
   TMDB_API_KEY=YOUR_API_KEY
   ```

6. Synchronise the Gradle dependencies.

7. Select an Android emulator or physical device.

8. Build and run the application.

## Security

The TMDB API key is stored in a local properties file excluded from version control through `.gitignore`.

Room Database and DataStore provide local persistence for movie records and application preferences.

## Limitations

- An internet connection is required to retrieve new movie information.
- Watchlist and viewing history are stored locally on the device.
- The application does not currently support account registration or cloud synchronisation.
- Movie information depends on the availability of the TMDB API.
- The adaptive grid layout is implemented on the Discover screen.

## Future Improvements

- User authentication and cloud synchronisation.
- Personalised movie recommendations.
- Genre-based filtering.
- Movie trailers.
- Additional sorting options.
- Personal movie reviews and ratings.

## Acknowledgements

Movie information and images are provided by The Movie Database (TMDB).

This product uses the TMDB API but is not endorsed or certified by TMDB.

