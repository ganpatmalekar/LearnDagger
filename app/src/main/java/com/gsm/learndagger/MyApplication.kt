package com.gsm.learndagger

import android.app.Application
import com.gsm.learndagger.data.HttpClient
import com.gsm.learndagger.di.component.ApplicationComponent
import com.gsm.learndagger.di.component.DaggerApplicationComponent
import com.gsm.learndagger.di.module.ApplicationModule
import javax.inject.Inject

class MyApplication : Application() {

    lateinit var applicationComponent: ApplicationComponent

    @Inject
    lateinit var httpClient: HttpClient

    override fun onCreate() {
        super.onCreate()
        getDependencies()
    }

    private fun getDependencies() {
        applicationComponent = DaggerApplicationComponent
            .builder()
            // Initially dagger will show deprecation on below line because
            // whatever the ApplicationModule is providing somehow we are not using at any places
            .applicationModule(ApplicationModule(this))
            .build()

        // Below line is used to scan the class for all the @Inject
        applicationComponent.inject(this)
    }
}