package com.gsm.learndagger.di.module

import android.content.Context
import androidx.fragment.app.Fragment
import com.gsm.learndagger.HomeViewModel
import com.gsm.learndagger.data.HttpClient
import com.gsm.learndagger.di.ActivityContext
import com.gsm.learndagger.di.FragmentScope
import dagger.Module
import dagger.Provides

@Module
class FragmentModule(private val fragment: Fragment) {

    @ActivityContext
    @Provides
    fun provideContext(): Context = fragment.requireContext()


    @FragmentScope
    @Provides
    fun providesHomeViewModel(httpClient: HttpClient): HomeViewModel = HomeViewModel(httpClient)
}