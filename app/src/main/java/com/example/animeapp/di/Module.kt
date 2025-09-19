package com.example.animeapp.di

import com.example.animeapp.data.remote.AnimeResponse
import com.example.animeapp.data.remote.Api
import com.example.animeapp.data.repository.AnimeRepositoryImp
import com.example.animeapp.domain.repository.AnimeRepository
import com.example.animeapp.util.BASE_URL
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton
import kotlin.jvm.java

@Module
@InstallIn(SingletonComponent::class)
object Module {
    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }
        return OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()
    }

    @Provides
    @Singleton
    fun providePokeMonApi(client: OkHttpClient): Api {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(Api::class.java)
    }


    @Provides
    @Singleton
    fun providePokeMonRepository(api:Api): AnimeRepository {
        return AnimeRepositoryImp(api)
        }
}

//this is a Dagger Hilt module that provides the important objects your app needs — like:
//Network client (OkHttpClient)
//API service (Retrofit)
//Data manager (Repository)
//And it gives them to Hilt so you don't have to create them manually every time.


//What does each function do?
//1️⃣ provideOkHttpClient()
//Creates a network client (OkHttpClient) with logging.
//So you can see all API calls and responses in Logcat (good for debugging).

//2️⃣ providePokeMonApi(client: OkHttpClient)
//Builds a Retrofit object using:
//    Your base URL
//The OkHttpClient from above
//Gson to convert JSON into Kotlin objects
//It finally creates your API interface (where you defined @GET functions).


//3️⃣ providePokeMonRepository(api: Api)
//Creates a Repository object that uses the API to fetch data.
//This keeps your UI/ViewModel clean by hiding the networking code.



