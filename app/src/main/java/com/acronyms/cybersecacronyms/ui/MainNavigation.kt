package com.acronyms.cybersecacronyms.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController


sealed class Screen(val route: String) {
    object Main : Screen("main")
    object Quiz : Screen("quiz")
    object Search : Screen("search")
    object Settings : Screen("settings")
    object Favorites : Screen("favorites")
}

@Composable
fun MainNavigation(
    viewModel: MainViewModel,
    navController: NavHostController = rememberNavController()
) {
    NavHost(navController = navController, startDestination = Screen.Main.route) {
        composable(Screen.Main.route) {
            MainScreen(
                viewModel = viewModel,
                onSettingsClick = { navController.navigate(Screen.Settings.route) },
                onQuizClick = { 
                    viewModel.startQuiz()
                    navController.navigate(Screen.Quiz.route) 
                },
                onSearchClick = { navController.navigate(Screen.Search.route) },
                onFavoritesClick = { navController.navigate(Screen.Favorites.route) }
            )
        }
        
        composable(Screen.Quiz.route) {
            QuizScreen(
                viewModel = viewModel,
                onBackClick = { 
                    viewModel.stopQuiz()
                    navController.popBackStack() 
                }
            )
        }
        
        composable(Screen.Search.route) {
            SearchScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Settings.route) {
            SettingsScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Favorites.route) {
            FavoritesScreen(
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
