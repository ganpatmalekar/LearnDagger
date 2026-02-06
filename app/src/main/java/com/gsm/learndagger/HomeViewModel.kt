package com.gsm.learndagger

import android.util.Log
import com.gsm.learndagger.data.HttpClient

class HomeViewModel(private val httpClient: HttpClient) {

    init {
        Log.d("HomeViewModel", "HttpClient in HomeViewModel: ${httpClient.hashCode()}")
    }
}