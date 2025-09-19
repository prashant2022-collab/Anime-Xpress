package com.example.animeapp.data.remote

import com.example.animeapp.util.networkutils.NetworkResult
import retrofit2.Response
import retrofit2.http.GET

interface Api {             //This is where you define API endpoints (functions for network calls)
    @GET("top/anime")      //You are making a GET request to the endpoint /top/anime.
    suspend fun getAnime():Response<AnimeResponse>        //The result you get back from the network call. It wraps a AnimeResponse object (the model you created earlier).
}                                                         //Response<T> is a Retrofit class that contains both:Response<T> is a Retrofit class that contains both:
                                                          //The data (AnimeResponse) if successful.
                                                          //The status info (code, error message, etc.).




// Why use **suspend** fun in Retrofit?

//Because network calls take time — they can't (and shouldn't) run on the main thread (the thread that handles UI).
//If you do, your app will freeze or crash.
//Kotlin’s **suspend** keyword tells the compiler:

//"This function may take time, so pause it without blocking the thread."
//Kotlin puts the function on a background thread.
//It uses coroutines to wait without blocking.
//When the response is ready, it comes back to the main thread (if needed).
