package com.example.animeapp.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.animeapp.data.remote.toPokeMonListUiState
import com.example.animeapp.domain.model.Anime
import com.example.animeapp.domain.repository.AnimeRepository
import com.example.animeapp.util.networkutils.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel

class ViewModel  @Inject constructor(private val repository: AnimeRepository): ViewModel() {
    private val _animeUiStateUi = MutableStateFlow<List< Anime>>(emptyList())
    val animeUiState = _animeUiStateUi.asStateFlow()
     init { /// works after the primary constructor before secondary constructor
         getAnimeData()
     }


     private fun getAnimeData(){
        viewModelScope.launch {
           val result =  repository.getAnime()
            when(result) {
                is NetworkResult.Success -> {

//                   _animeUiStateUi.update {
//                       result.data?.toPokeMonListUiState()?: emptyList()
//
//                       // Optional: Log mapped UI state
//                       val mappedData = result.data?.toPokeMonListUiState()
//                       Log.d("UI_STATE", "Mapped UI Data: $mappedData")
//                   }

                    Log.d("API_SUCCESS", "Data received: ${result.data}") // ✅ Log raw data

                    _animeUiStateUi.update {
                        result.data?.toPokeMonListUiState() ?: emptyList()
                    }

                    // Optional: Log mapped UI state
                    val mappedData = result.data?.toPokeMonListUiState()
                    Log.d("UI_STATE", "Mapped UI Data: $mappedData")
                }
                else ->{
                    Log.e("hello",result.toString())
                }
            }
            }
        }
    }

//✅ 1. @HiltViewModel
// Tells Hilt that this class is a ViewModel and it will automatically provide dependencies like AnimeRepository.

//✅ 2. class ViewModel @Inject constructor(...)
//The ViewModel is created with the help of Hilt DI.
//It receives an instance of AnimeRepository automatically using @Inject.

//✅ 3. private val _animeUiStateUi = MutableStateFlow<List<AnimeUiState>>(emptyList())
//A MutableStateFlow that holds the list of anime items.
//This is private so it can't be changed from outside.

//✅ 4. val animeUiState = _animeUiStateUi.asStateFlow()
//This exposes the state as a read-only flow to the UI (Jetpack Compose).
// The UI can observe changes but can’t modify the list directly.

//✅ 5. init { getAnimeData() }
//init block runs as soon as the ViewModel is created.
//It calls getAnimeData() to automatically fetch anime data when the screen opens.

//✅ 7. when(result) { ... }
//Checks if the network call was successful:
//✅ If Success → prints anime data in Logcat.
//❌ If error → prints error info.


//✅ 6. fun getAnimeData()
//This function does:
//Starts a coroutine using viewModelScope.launch (so it runs in background).
//Calls repository.getAnime() — this is the suspend function that calls your API.
//Gets a result inside result, which could be:
//Success
//Error
//Loading (if you handle that too)



