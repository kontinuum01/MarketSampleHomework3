package ru.gb.android.homework3.presentation.product.di

import dagger.Binds
import dagger.Module
import ru.gb.android.homework3.presentation.product.ProductStateFactory
import ru.gb.android.homework3.presentation.product.ProductStateFactoryImpl

@Module
interface ProductModule {
    @Binds
    fun bindsProductStateFactory (
        productStateFactoryImpl: ProductStateFactoryImpl
    ) : ProductStateFactory
}