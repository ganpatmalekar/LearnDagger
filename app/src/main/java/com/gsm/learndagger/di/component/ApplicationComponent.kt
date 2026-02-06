package com.gsm.learndagger.di.component

import com.gsm.learndagger.MyApplication
import com.gsm.learndagger.data.HttpClient
import com.gsm.learndagger.di.module.ApplicationModule
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [ApplicationModule::class])
interface ApplicationComponent {

    fun inject(application: MyApplication)

    fun getHttpClient(): HttpClient

}