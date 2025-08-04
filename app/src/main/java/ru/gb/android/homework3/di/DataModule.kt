package ru.gb.android.homework3.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import dagger.Module
import dagger.Provides
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import retrofit2.Retrofit
import ru.gb.android.homework3.data.product.ProductApiService
import ru.gb.android.homework3.data.product.ProductLocalDataSource
import ru.gb.android.homework3.data.promo.PromoApiService
import ru.gb.android.homework3.data.promo.PromoLocalDataSource

@Module
object DataModule {

    @Provides
    fun provideCoroutineDispatcher(): CoroutineDispatcher {
        return Dispatchers.IO
    }

    @Provides
    fun provideProductApiService(
        retrofit: Retrofit
    ): ProductApiService {
        return retrofit.create(ProductApiService::class.java)
    }

    @Provides
    fun provideProductLocalDataSource(
        context : Context
    ): ProductLocalDataSource {
        return ProductLocalDataSource(
            dataStore = context.appDataStore,
        )
    }
    @Provides
    fun providePromoApiService(
        retrofit: Retrofit
    ): PromoApiService {
        return retrofit.create(PromoApiService::class.java)
    }

    @Provides
    fun providePromoLocalDataSource(
        context: Context
    ): PromoLocalDataSource {
        return PromoLocalDataSource(
            dataStore = context.appDataStore,
        )
    }
    private val Context.appDataStore: DataStore<Preferences> by preferencesDataStore(name = "app")
}