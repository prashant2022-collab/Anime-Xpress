package com.example.animeapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.animeapp.domain.model.Anime
import com.example.animeapp.presentation.ContentScreen
import com.example.animeapp.presentation.ViewScreen
import com.example.animeapp.presentation.animes.AnimesScreen
import com.example.animeapp.presentation.animes.AnimesViewModel

@Composable
fun Navigation(
    navController: NavHostController,
    //animeList: List<Anime>,
    modifier: Modifier = Modifier
) {
    NavHost(
        modifier = modifier,
        startDestination = Routes.Home.route,
        navController = navController
    ) {

        composable(Routes.Home.route) {
            AnimesScreen(
                modifier = Modifier,
                viewModel = hiltViewModel<AnimesViewModel>(),
                navController = navController
            )
        }

//        composable(Routes.Home.route) {
//            ViewScreen(  animeList = animeList,
//                modifier = modifier,
//                navController = navController,
//                viewModel = hiltViewModel<AnimesViewModel>()
//            )
//        }
        composable(Routes.Video.route) {
            ContentScreen()
        }
    }
}