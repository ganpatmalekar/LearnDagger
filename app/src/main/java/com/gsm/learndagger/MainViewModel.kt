package com.gsm.learndagger

import android.util.Log
import com.gsm.learndagger.data.HttpClient
import com.gsm.learndagger.di.ActivityScope
import javax.inject.Inject

// Scoped Annotation
@ActivityScope
class MainViewModel @Inject constructor(private val httpClient: HttpClient) {

    init {
        Log.d("MainViewModel", "HttpClient in MainViewModel: ${httpClient.hashCode()}")
    }

}