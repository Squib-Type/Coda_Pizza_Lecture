package com.example.codapizzalecture.model

import com.example.codapizzalecture.model.Topping
import com.example.codapizzalecture.model.ToppingPlacement.*
import kotlinx.parcelize.Parcelize
import android.os.Parcelable

@Parcelize
data class Pizza(
    val toppings: Map<Topping, ToppingPlacement> = emptyMap()

): Parcelable{
    val price: Double
        get() = 9.99 + toppings.asSequence()
            .sumOf{ (_, toppingPlacement) ->
            when (toppingPlacement) {
                LeftSide, RightSide -> 0.5
                All -> 1.0
            }
            }
    fun withTopping(topping: Topping, placement: ToppingPlacement?): Pizza {
        return copy(
            toppings = if (placement == null) {
                toppings - topping
            } else {
                toppings + (topping to placement)
            }
        )
    }

}
