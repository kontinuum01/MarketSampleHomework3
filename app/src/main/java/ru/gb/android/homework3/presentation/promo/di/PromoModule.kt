package ru.gb.android.homework3.presentation.promo.di

import dagger.Binds
import dagger.Module
import ru.gb.android.homework3.presentation.promo.PromoStateFactory
import ru.gb.android.homework3.presentation.promo.PromoStateFactoryImpl

@Module
interface PromoModule {
    @Binds
    fun bindsPromoStateFactory(
        promoSateFactoryImpl: PromoStateFactoryImpl
    ): PromoStateFactory
}