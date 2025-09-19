package com.example.animeapp.presentation.animes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.animeapp.presentation.AnimeCard

@Composable
fun AnimesScreen(
    modifier: Modifier = Modifier,
    viewModel: AnimesViewModel,
    navController : NavController
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    if (uiState.isLoading){
      Box(modifier = Modifier.fillMaxSize(),
          contentAlignment = Alignment.Center) { CircularProgressIndicator() }
    }
    else if (uiState.errorMsg != null){
        Box(modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center) { Text(text = uiState.errorMsg ?: "An error occurred") }
    } else{
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(8.dp), verticalArrangement = Arrangement.spacedBy(2.dp) // space between cards
        ) {
            items(uiState.allAnime) { anime ->
                AnimeCard(anime = anime, navController=navController)
            }
        }
    }
}