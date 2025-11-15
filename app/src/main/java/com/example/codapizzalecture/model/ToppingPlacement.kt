package com.example.codapizzalecture.model

import com.example.codapizzalecture.R
import androidx.annotation.StringRes

enum class ToppingPlacement(
    @StringRes val label: Int

){
    LeftSide(R.string.placement_left),
    RightSide(R.string.placement_right),
    All(R.string.placement_all),

}