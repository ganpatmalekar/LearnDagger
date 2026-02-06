package com.gsm.learndagger.di.component

import com.gsm.learndagger.ui.MainActivity
import com.gsm.learndagger.di.ActivityScope
import com.gsm.learndagger.di.module.ActivityModule
import dagger.Component

@ActivityScope
@Component(dependencies = [ApplicationComponent::class], modules = [ActivityModule::class])
interface ActivityComponent {

    fun inject(activity: MainActivity)
}