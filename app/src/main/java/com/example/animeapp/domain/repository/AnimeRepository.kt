package com.example.animeapp.domain.repository

import com.example.animeapp.data.remote.AnimeResponse
import com.example.animeapp.util.networkutils.NetworkResult

interface AnimeRepository {
    suspend fun getAnime(): NetworkResult<AnimeResponse?>
}

//“I don’t care how you fetch anime data — just give me a NetworkResult when I call getAnime().”
//Returns → NetworkResult<AnimeResponse?>
//The result could be:
//✅ Success with AnimeResponse data.
//❌ Error if something goes wrong (like no internet).
//The ? means the response can be null.