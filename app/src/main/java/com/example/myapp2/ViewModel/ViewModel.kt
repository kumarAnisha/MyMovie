package com.example.myapp2.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapp2.Search
import com.example.myapp2.UiState
import com.example.myapp2.repo.Repositary
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ViewModel @Inject constructor(val repo: Repositary) : ViewModel(){
    private var page = 1
    private var _movieList = MutableLiveData<UiState<List<Search>>>()
    var movieState = _movieList
    private var _detailMovieList = MutableLiveData<UiState<Search>>()
    var detailMovieList = _detailMovieList
    fun getAllMoview(){
        viewModelScope.launch {
            try{
                _movieList.postValue(UiState.Loading)
                //https://omdbapi.com/?apikey=7704ffa2&s=HARRY_POTTER&page=1
            val response = repo.getAllMovies("7704ffa2","HARRY_POTTER",page.toString())
                val data  = response.body()?.Search?: emptyList()
            if(response.isSuccessful){
                println(response.body())
                _movieList.postValue(UiState.Success(data))
            }
            }
            catch (e: Exception){
                _movieList.postValue(UiState.Error(e.message.toString()))
            }

        }

    }
    fun getDetailMoview(i: String){
        viewModelScope.launch {
            try{
                _detailMovieList.postValue(UiState.Loading)
                val response = repo.getDetailMovie(i,"HARRY_POTTER")
                if(response.isSuccessful){
                    _detailMovieList.postValue(response.body() as UiState<Search>?)
                }
            }
            catch (e: Exception){
                _detailMovieList.postValue(UiState.Error(e.message.toString()))
            }

        }

    }
}