package ru.gb.android.homework3.di

import android.content.Context
import dagger.BindsInstance
import dagger.Component
import ru.gb.android.homework3.presentation.product.di.ProductComponent
import ru.gb.android.homework3.presentation.promo.di.PromoDependencies
import javax.inject.Singleton

@Singleton
@Component(
    modules = [DataModule::class,
        NetworkModule::class,
        SubcomponentsModule::class]
)
interface AppComponent: PromoDependencies {
    @Component.Factory
    interface Factory {
        fun create(@BindsInstance context: Context): AppComponent
    }

    fun productComponentFactory(): ProductComponent.Factory

}