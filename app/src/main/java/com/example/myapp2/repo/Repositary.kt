package com.example.myapp2.repo

import com.example.myapp2.ApiInterface
import com.example.myapp2.MovieItem
import com.example.myapp2.Search
import retrofit2.Response
import javax.inject.Inject

class Repositary @Inject constructor(val apiInterface: ApiInterface) {
    suspend fun getAllMovies(apikey: String , search: String = "HARRY_POTTER", page: String): Response<MovieItem>{
        return apiInterface.getAllMovies(apikey, search, page )
    }
    suspend fun getDetailMovie(i:String, apiKey:String ) : Response<Search>{
        return apiInterface.getMovieDetail(i,apiKey)
    }
}