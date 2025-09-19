package com.example.animeapp.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


import androidx.compose.ui.viewinterop.AndroidView
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.YouTubePlayer
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.listeners.AbstractYouTubePlayerListener
import com.pierfrancescosoffritti.androidyoutubeplayer.core.player.views.YouTubePlayerView

@Preview
@Composable
fun ContentScreen() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.dp)
            .background(Color.Black) // Set black background here
    ) {
//      step 1  // movie trailer

        Spacer(modifier = Modifier.height(10.dp))
        // ✅ YouTube player inside column
        YouTubePlayer(videoId = "Oextk-If8HQ")
        Spacer(modifier = Modifier.height(20.dp))

        Text(
            text = "Somewhere we only know", style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.align(Alignment.CenterHorizontally),
            fontSize = 30.sp,
            color = Color.White,
            fontWeight = FontWeight.ExtraBold,
            overflow = TextOverflow.Clip
        )

        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(
                        text = "Actor ", fontSize = 16.sp,color = Color(0xFF1E88E5),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Shah Rukh Khan", fontSize = 16.sp, color = Color.LightGray,
                        fontWeight = FontWeight.Bold
                    )
                }

            }
            item {
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(
                        text = " Genre ", fontSize = 16.sp,color = Color(0xFF1E88E5),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = " Romantic ", fontSize = 16.sp, color = Color.LightGray,
                        fontWeight = FontWeight.Bold
                    )
                }

            }
            item {
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(
                        text = " Rating ", fontSize = 16.sp,color = Color(0xFF1E88E5),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = " 9.8⭐", fontSize = 16.sp, color = Color.LightGray,
                        fontWeight = FontWeight.Bold
                    )
                }

            }

            item {
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(
                        text = " 🎞️Episodes ", fontSize = 16.sp,color = Color(0xFF1E88E5),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = " 5 ", fontSize = 16.sp, color = Color.LightGray,
                        fontWeight = FontWeight.Bold
                    )
                }

            }

            item {
                Column (
                    horizontalAlignment = Alignment.CenterHorizontally
                ){
                    Text(
                        text = " Year ", fontSize = 16.sp,color = Color(0xFF1E88E5),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = " 1980", fontSize = 16.sp, color = Color.LightGray,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "About the movie",
            fontSize = 18.sp,
            color = Color(0xFF1E88E5),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )
        Spacer(modifier = Modifier.height(10.dp))

        Column(
            modifier = Modifier.verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "I walked across an empty land\n" +
                        "I knew the pathway like the back of my hand\n" +
                        "I felt the earth beneath my feet\n" +
                        "Sat by the river and it made me complete\n" +
                        "Oh, simple thing, where have you gone?\n" +
                        "I'm getting old, and I need something to rely on\n" +
                        "So, tell me when you're gonna let me in\n" +
                        "I'm getting tired, and I need somewhere to begin\n" +
                        "I came across a fallen tree\n" +
                        "I felt the branches of it looking at me\n" +
                        "Is this the place we used to love?\n" +
                        "Is this the place that I've been dreaming of?\n" +
                        "Oh, simple thing, where have you gone?\n" +
                        "I'm getting old, and I need something to rely on\n" +
                        "So, tell me when you're gonna let me in\n" +
                        "I'm getting tired, and I need somewhere to begin\n" +
                        "And if you have a minute, why don't we go\n" +
                        "Talk about it somewhere only we know?\n" +
                        "This could be the end of everything\n" +
                        "So, why don't we go somewhere only we know?\n" +
                        "Somewhere only we know\n" +
                        "Oh, simple thing, where have you gone?\n" +
                        "I'm getting old, and I need something to rely on\n" +
                        "So, tell me when you're gonna let me in\n" +
                        "I'm getting tired, and I need somewhere to begin\n" +
                        "And if you have a minute, why don't we go\n" +
                        "Talk about it somewhere only we know?\n" +
                        "This could be the end of everything\n" +
                        "So, why don't we go?\n" +
                        "So, why don't we go?\n" +
                        "Ooh, oh-oh\n" +
                        "Ah, oh\n" +
                        "This could be the end of everything\n" +
                        "So, why don't we go somewhere only we know?\n" +
                        "Somewhere only we know ",
                fontWeight = FontWeight.ExtraLight, color = Color(0xFFF0F0F0),
                fontSize = 25.sp, lineHeight = 24.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.CenterHorizontally)
                    .padding(8.dp, 0.dp, 8.dp, 0.dp)
            )
        }
    }
}


@Composable
fun YouTubePlayer(videoId: String, modifier: Modifier = Modifier) {
    val lifecycleOwner = androidx.lifecycle.compose.LocalLifecycleOwner.current

    AndroidView(
        factory = { context ->
            YouTubePlayerView(context).apply {
                lifecycleOwner.lifecycle.addObserver(this)  // Handle lifecycle for proper player behavior

                addYouTubePlayerListener(object : AbstractYouTubePlayerListener() {
                    override fun onReady(youTubePlayer: YouTubePlayer) {
                        youTubePlayer.loadVideo(videoId, 0f)
                    }
                })
            }
        },
        modifier = modifier
            .fillMaxWidth()
            .height(200.dp)
    )
}