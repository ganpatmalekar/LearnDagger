package com.gsm.learndagger.di.module

import android.app.Activity
import android.content.Context
import com.gsm.learndagger.di.ActivityContext
import com.gsm.learndagger.di.ActivityScope
import dagger.Module
import dagger.Provides

@Module
class ActivityModule (private val activity: Activity) {

    @ActivityContext
    @Provides
    fun provideContext(): Context {
        return activity
    }

    @ActivityScope
    @Provides
    fun provideString(): String {
        return "Hello Dagger"
    }

}