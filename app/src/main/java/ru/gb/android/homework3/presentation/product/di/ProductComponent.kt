package ru.gb.android.homework3.presentation.product.di

import dagger.Subcomponent
import ru.gb.android.homework3.presentation.product.ProductListFragment

@FragmentScope
@Subcomponent(
    modules = [ProductModule::class]
)
interface ProductComponent {
    @Subcomponent.Factory
    interface Factory {
        fun create(): ProductComponent
    }

    fun inject(productListFragment: ProductListFragment)
}