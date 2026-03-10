package com.example.thirtydays_wellness.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class WellnessDay(
    val dayNumber: Int,
    @get:StringRes val titleRes: Int,
    @get:StringRes val descriptionRes: Int,
    @get:DrawableRes val imageRes: Int
)
