package com.example.animeapp.data.repository

import com.example.animeapp.data.remote.AnimeResponse
import com.example.animeapp.data.remote.Api
import com.example.animeapp.domain.repository.AnimeRepository
import com.example.animeapp.util.networkutils.NetworkResult
import com.example.animeapp.util.networkutils.safeApiCall
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

import javax.inject.Inject

class AnimeRepositoryImp @Inject constructor(  private val api: Api): AnimeRepository  {


     override suspend fun getAnime(): NetworkResult<AnimeResponse?> {
         // 1st method ( by default it will run on the background)
        //  return safeApiCall { api.getAnime() }


         // 2nd method ( best practice )
//        This says clearly: “Run this on the background I/O thread.”
//        Dispatchers.IO is made for network/database work.
//        Safer and more professional.

         return withContext(Dispatchers.IO) {
             safeApiCall { api.getAnime()}
         }
    }

}

//This function calls your API to get anime data and wraps the result in a
//NetworkResult (probably a sealed class like Success, Error, etc.).


