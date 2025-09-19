package com.example.animeapp.domain.model

import com.example.animeapp.data.remote.Cast

data class Anime (
    val title: String = "",
    val numberOfEpisode: Int = 0,
    val rating: Float = 0.0f,
    val posterImg:String? = null,
    val synopsis: String = "",
    val year: Int? = null,
    val mainCast: List<Cast>? = null,
    val trailer: String? = null,
    val id: Int? = null,

)

//This is your UI model that contains
//the exact data your screen needs —
//nothing more, nothing less.