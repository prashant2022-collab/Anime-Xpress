package com.example.animeapp.presentation


import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import coil.compose.AsyncImage
import com.example.animeapp.domain.model.Anime
import com.example.animeapp.navigation.Navigation
import com.example.animeapp.navigation.Routes
import com.example.animeapp.ui.theme.AnimeAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
//        val viewModel: ViewModel by viewModels()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AnimeAppTheme {
                //val uiState = viewModel.animeUiState.collectAsStateWithLifecycle().value
                val navController = rememberNavController()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.Black,
                ) { innerPadding ->
                    Navigation(navController=navController,
                        //animeList = uiState,
                        modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// The reusable composable (can take parameters)
@Composable
fun AnimeCard(anime: Anime, modifier: Modifier = Modifier, navController: NavController) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(7.dp)
            .clickable {
                try {
                    navController.navigate(Routes.Video.route)
                } catch (d: Exception) {
                    Log.d("AnimeCard", "Navigation failed: ${d.localizedMessage}")
                }
            },
        shape = RoundedCornerShape(10.dp),
        elevation = CardDefaults.cardElevation(20.dp),
        colors = CardDefaults.cardColors(Color(0xFF3A3A3A)),
        ) {
        Column(modifier = Modifier.padding(10.dp)) {
            // Poster image
            AsyncImage(
                model = anime.posterImg,
                contentDescription = anime.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(158.dp),
                contentScale = ContentScale.Crop
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = anime.title, style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.align(Alignment.CenterHorizontally),
                fontSize = 25.sp,
                color = Color.White,
                fontWeight = FontWeight.ExtraBold,
            )
            Spacer(modifier = Modifier.height(5.dp))

        }

        Row(
            horizontalArrangement = Arrangement.SpaceEvenly,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                "⭐Rating ${anime.rating}", style = MaterialTheme.typography.bodySmall,
                fontSize = 20.sp, fontWeight = FontWeight.SemiBold, color = Color.LightGray
            )
            Text(
                "\uD83C\uDFAC ${anime.numberOfEpisode} episodes", style = MaterialTheme.typography.bodySmall,
                fontSize = 20.sp, fontWeight = FontWeight.SemiBold,color = Color.LightGray
            )
        }
    }
}

@Composable
fun ViewScreen(
    animeList: List<Anime>,
    modifier: Modifier = Modifier,
    navController: NavController
//    onClick: () -> Unit = {}
) {


    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(8.dp), verticalArrangement = Arrangement.spacedBy(2.dp) // space between cards
    ) {
        items(animeList) { anime ->
            AnimeCard(anime = anime,navController=navController,)
        }
    }
}