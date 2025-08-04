package ru.gb.android.homework3.presentation.promo.di

import dagger.Component
import ru.gb.android.homework3.presentation.product.di.FragmentScope
import ru.gb.android.homework3.presentation.promo.PromoListFragment

@FragmentScope
@Component(
    modules = [PromoModule::class],
    dependencies = [PromoDependencies::class]
)
interface PromoComponent {
    @Component.Factory
    interface Factory{
        fun create(promoDependensies: PromoDependencies): PromoComponent
    }

    fun inject(promoListFragment: PromoListFragment)
}