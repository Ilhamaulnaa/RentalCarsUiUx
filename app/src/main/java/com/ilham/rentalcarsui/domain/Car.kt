package com.ilham.rentalcarsui.domain

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.ilham.rentalcarsui.R
import com.ilham.rentalcarsui.ui.theme.Primary
import com.ilham.rentalcarsui.ui.theme.Secondary

data class Car(

    val name: String,
    @DrawableRes val image: Int,
    val color: Color,
    @DrawableRes val logo: Int,
    val recommendation: Int,
    val recommendationRate: Float,
    val rentalDays: Int,
    val price: Int,
    val recommenders: List<Int>,
    val bgColor: Color

)

val luxuriousCars = listOf(
    Car(
        name = "Ferrari SF90 Stradale",
        image = R.drawable.ferrary_car,
        color = Color.Red,
        logo = R.drawable.ferrary_logo,
        recommendation = 97,
        recommendationRate = 4.8f,
        rentalDays = 7,
        price = 759,
        recommenders = listOf(
            R.drawable.m2, R.drawable.w1, R.drawable.w2
        ),
        bgColor = Primary
    ),
    Car(
        name = "Rolls-Royce Phantom",
        image = R.drawable.royce_car,
        color = Color.Black,
        logo = R.drawable.royce_logo,
        recommendation = 98,
        recommendationRate = 4.7f,
        rentalDays = 10,
        price = 799,
        recommenders = listOf(
            R.drawable.m1, R.drawable.w2, R.drawable.m3
        ),
        bgColor = Secondary
    ),
    Car(
        name = "Porsche 911 Turbo S",
        image = R.drawable.porche_car,
        color = Color.Yellow,
        logo = R.drawable.porche_logo,
        recommendation = 99,
        recommendationRate = 4.8f,
        rentalDays = 6,
        price = 689,
        recommenders = listOf(
            R.drawable.m3, R.drawable.w1, R.drawable.m1
        ),
        bgColor = Primary
    ),
    Car(
        name = "Lamborghini Aventador",
        image = R.drawable.lamborgini_car,
        color = Color.White,
        logo = R.drawable.lamborgini_logo,
        recommendation = 97,
        recommendationRate = 4.9f,
        rentalDays = 5,
        price = 649,
        recommenders = listOf(
            R.drawable.w1, R.drawable.w2, R.drawable.m2
        ),
        bgColor = Secondary
    )
)
