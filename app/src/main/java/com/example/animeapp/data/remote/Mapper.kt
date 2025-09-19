package com.example.animeapp.data.remote

import com.example.animeapp.domain.model.Anime

//doubt??

fun AnimeResponse.toPokeMonListUiState(): List<Anime> {  //This is an extension function for AnimeResponse.
//    It converts the response into a list of AnimeUiState, which is a cleaner format for UI.
    return this.data.mapNotNull { pokeMonItem ->
        pokeMonItem?.let {
            Anime(
                title = it.title.orEmpty(),
                numberOfEpisode = it.noOfEpisodes ,
                rating = it.rating ,
                posterImg = it.posterImage.jpg.imageUrl,
                year = it.year,
                trailer = it.trailer?.url.orEmpty(),
                synopsis = it.synopsis.orEmpty(),
                mainCast = it.mainCast?: emptyList(),
                id = it.id
            )
        }
    }
}

// summmary
//This function helps you:
//Cleanly transform API response into UI models.
//Avoid handling nested data or nulls in the UI layer.
//Keep ViewModel/Compose code simple and readable.