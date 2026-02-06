package com.gsm.learndagger.di.module

import android.content.Context
import com.gsm.learndagger.MyApplication
import com.gsm.learndagger.data.HttpClient
import com.gsm.learndagger.di.ApplicationContext
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class ApplicationModule(private val application: MyApplication) {

    @ApplicationContext
    @Provides
    fun provideContext(): Context {
        return application
    }

    @Singleton
    @Provides
    fun provideHttpClient(): HttpClient {
        return HttpClient()
    }
}