package com.example.myapp2.di

import com.example.myapp2.ApiInterface
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class NetworkClass {
    @Singleton
    @Provides
    //https://omdbapi.com/?apikey=7704ffa2&s=HARRY_POTTER&page=1
    fun provideRetrofit(): Retrofit{
       return Retrofit.Builder()
            .baseUrl("https://omdbapi.com")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
    @Provides
    @Singleton
    fun provideApiInterface(retrofit: Retrofit) : ApiInterface{
        return retrofit.create(ApiInterface::class.java)
    }
}