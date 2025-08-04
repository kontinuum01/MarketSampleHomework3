package ru.gb.android.homework3.presentation.promo

import ru.gb.android.homework3.domain.promo.Promo
import javax.inject.Inject

interface PromoStateFactory {
    fun map(promo: Promo): PromoState
}

class PromoStateFactoryImpl @Inject constructor() : PromoStateFactory {
   override fun map(promo: Promo): PromoState {
        return PromoState(
            id = promo.id,
            name = promo.name,
            image = promo.image,
            description = promo.description,
        )
    }
}
