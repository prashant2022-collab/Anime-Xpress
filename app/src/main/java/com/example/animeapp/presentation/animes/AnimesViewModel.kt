package com.example.animeapp.presentation.animes

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.animeapp.data.remote.toPokeMonListUiState
import com.example.animeapp.domain.repository.AnimeRepository
import com.example.animeapp.util.networkutils.NetworkResult
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AnimesViewModel @Inject constructor(private val animeRepository: AnimeRepository): ViewModel() {

    private val _uiState = MutableStateFlow(AnimesUiState())
     val uiState = _uiState.asStateFlow()

    init {
        loadAllAnimies()
    }

    private fun loadAllAnimies() {
        viewModelScope.launch {
            _uiState.update {
                it.copy(isLoading = true, errorMsg = null )
            }
          val animeList =  animeRepository.getAnime()
            when(animeList){
                is NetworkResult.Success -> {
                    _uiState.update {
                        it.copy(isLoading = false, errorMsg = null, allAnime = animeList.data?.toPokeMonListUiState() ?: emptyList())
                    }
                }
                is NetworkResult.Error -> {
                    _uiState.update {
                        it.copy(isLoading = false, errorMsg = animeList.message)
                    }
                }
                else -> {}
            }


        }
    }
}