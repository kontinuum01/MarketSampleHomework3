package ru.gb.android.homework3.di

import dagger.Module
import ru.gb.android.homework3.presentation.product.di.ProductComponent
import ru.gb.android.homework3.presentation.promo.di.PromoComponent

@Module(
    subcomponents = [ProductComponent::class ]
)
object SubcomponentsModule {
}