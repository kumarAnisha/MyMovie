package com.example.myapp2


import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiInterface {
    //https://omdbapi.com/?apikey=7704ffa2&s=HARRY_POTTER&page=1
    @GET("/")
    suspend fun getAllMovies(@Query("apikey") apiKey: String, @Query("s") search: String, @Query("page") page: String): Response<MovieItem>

    //http://www.omdbapi.com/?i={imdbID}&apikey={API_KEY}
    @GET("/")
    suspend fun getMovieDetail(@Query("i") i: String, @Query("apikey") apiKey: String): Response<Search>

}