package com.example.animeapp.presentation.animes

import com.example.animeapp.domain.model.Anime

data class AnimesUiState(
    val isLoading : Boolean = true,
    val errorMsg : String? = null,
    val allAnime : List<Anime> = emptyList()
)
