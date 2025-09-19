package com.example.animeapp.util.networkutils

sealed interface NetworkResult<out T> {
    data class Success<out T>(val data: T) : NetworkResult<T>
    data class Error(val message: String, val throwable: Throwable? = null) : NetworkResult<Nothing>
    data object Loading : NetworkResult<Nothing>
}

//The NetworkResult is a sealed interface that helps you handle the result of a network call in a clean and organized way. It tells you whether your API call was successful, failed, or is still in progress.

// It has three types:
//Success — means the API call worked and you got some data (like a list of anime).
// This data is stored inside the Success class.

//Error — means something went wrong, like no internet or a server issue.
// It gives you an error message and optionally some technical details (called a Throwable) to help with debugging.

//Loading — means the request is still happening. You can use this to show a loading spinner or progress bar in your app so the user knows something is happening.
//This setup makes it very easy to check what’s going on in your ViewModel or UI using a when block — you can show data if it's a success, show an error message if something failed, or show a loading animation while waiting for the result. It keeps your code neat and easy to manage.


//Sealed interface = fixed set of types
//Used to represent specific states or results
//Helps make your code cleaner, safer, and easier to manage

