package com.example.storyapp.di

import android.content.Context
import com.example.storyapp.data.preferences.UserPreference
import com.example.storyapp.data.preferences.dataStore
import com.example.storyapp.data.repository.UserRepository
import com.example.storyapp.data.retrofit.api.ApiConfig
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

object Injection {
    fun provideRepository(context: Context): UserRepository {
        val pref = UserPreference.getInstance(context.dataStore)
        val user = runBlocking { pref.getSession().first() }
        val apiService = ApiConfig.getApiService(user.token)
        return UserRepository.getInstance(pref, apiService)
    }
}