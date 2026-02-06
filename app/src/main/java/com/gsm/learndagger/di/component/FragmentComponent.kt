package com.gsm.learndagger.di.component

import com.gsm.learndagger.ui.HomeFragment
import com.gsm.learndagger.di.FragmentScope
import com.gsm.learndagger.di.module.FragmentModule
import dagger.Component

@FragmentScope
@Component(dependencies = [ApplicationComponent::class], modules = [FragmentModule::class])
interface FragmentComponent {

    fun inject(fragment: HomeFragment)
}