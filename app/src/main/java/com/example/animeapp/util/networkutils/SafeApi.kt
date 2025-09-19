package com.example.animeapp.util.networkutils

import retrofit2.Response

suspend fun <T> safeApiCall(apiCall: suspend () -> Response<T>): NetworkResult<T> {
    return try {
        val response = apiCall()
        if (response.isSuccessful) {
            response.body()?.let {
                NetworkResult.Success(it)
            } ?: NetworkResult.Error("Empty response body")
        } else {
            NetworkResult.Error("Error code ${response.code()}:${response.message()}")
        }
    } catch (e: Exception) {
        NetworkResult.Error("Network error: ${e.localizedMessage}", e)
    }
}


//suspend fun <T> safeApiCall(...) is a helper function used to safely make API calls and handle success or error cases in one place.
//It returns a NetworkResult, which can be:
//Success → API call worked fine and gave data.
//Error → Something went wrong (server issue, empty response, crash, etc.)


//🧠 What’s happening inside?
//try { ... } catch { ... }
//It tries to call the API and catch any crash or network failure.
//val response = apiCall()
//It actually performs the API request (e.g., calling getAnime()).
//If response is successful (2xx):
//It checks if there’s a body (data).
//If yes → wraps the data in NetworkResult.Success.
//If body is empty → returns NetworkResult.Error.
//If response is not successful (4xx or 5xx):
//Returns an error with the response code and message.
//If something crashes (like no internet):
//The catch block returns a NetworkResult.Error with the error message and exception.
