package com.zainul.submissionandroidintermediate.di

import android.content.Context
import com.zainul.submissionandroidintermediate.api.APIConfig
import com.zainul.submissionandroidintermediate.database.StoryDatabase
import com.zainul.submissionandroidintermediate.repository.MainRepository

object Injection {
    fun provideRepository(context: Context): MainRepository {
        val database = StoryDatabase.getDatabase(context)
        val apiService = APIConfig.getApiService()
        return MainRepository(database, apiService)
    }
}