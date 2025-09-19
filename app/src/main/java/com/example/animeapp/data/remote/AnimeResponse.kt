package com.example.animeapp.data.remote

import com.google.gson.annotations.SerializedName

//This is the top-level object you get from the API.
//JSON has a field "data" which contains a list of anime items.
//You're storing that list in the data variable.

data class AnimeResponse(
    @SerializedName("data") val data : List<AnimeItems>
)

data class AnimeItems(
    @SerializedName("mal_id") val id: Int?,
    @SerializedName("episodes")  val noOfEpisodes : Int,
    @SerializedName("title")     val title  : String,
    @SerializedName("score")     val rating : Float,
    @SerializedName("images")    val posterImage : ImageFormat,
    @SerializedName("synopsis")  val synopsis : String,
    @SerializedName("trailer")   val trailer : Trailer?,
    @SerializedName("year")      val year : Int?,
    @SerializedName("demographics") val mainCast: List<Cast>?,
)

data class ImageUrl(
    @SerializedName("image_url")      val imageUrl : String,
    @SerializedName("small_image_url") val smallImageUrl : String,
    @SerializedName("large_image_url") val largeImageUrl : String
)

data class ImageFormat(
    @SerializedName("jpg") val jpg : ImageUrl
)

data class Trailer(
    @SerializedName("url") val url : String
)
data class Cast(
    @SerializedName("name") val name : String
)



//summary
//these data classes help Retrofit and Gson convert JSON responses into usable Kotlin objects so you can
// easily show anime details like title, rating, images, and description in your app.


