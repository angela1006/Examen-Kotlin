package com.turingalan.examen.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.turingalan.examen.ui.Route
import com.turingalan.examen.ui.detail.BookDetailScreen
import com.turingalan.examen.ui.results.BookListScreen
import com.turingalan.examen.ui.search.BookSearchScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
) {

    val navController = rememberNavController()
    val startDestination = Route.List.route
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Books") }
            )
        }
    ) { paddingValues ->
        Modifier.padding(paddingValues)


        NavHost(
            navController = navController,
            startDestination = startDestination
        ) {
            // Pantalla de la lista
            composable(Route.Search.route) {
                BookListScreen(
                    onShowDetail = {
                        navController.navigate(Route.List.route)
                    }
                )
            }
            composable(
                route = "bookdetails/{id}",
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getLong("id") ?: 0
                BookDetailScreen(
                    bookId = id
                )
            }
        }
    }
}





