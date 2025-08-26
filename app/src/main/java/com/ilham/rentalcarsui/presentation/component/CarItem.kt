package com.ilham.rentalcarsui.presentation.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ilham.rentalcarsui.R
import com.ilham.rentalcarsui.domain.Car
import com.ilham.rentalcarsui.ui.theme.Primary
import com.ilham.rentalcarsui.ui.theme.RentalCarsUiTheme

@Composable
fun CarItem(
    modifier: Modifier = Modifier,
    car: Car
) {
    Box(
        modifier = modifier
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(40.dp))
            .background(car.bgColor)
    ) {
        Image(
            painter = painterResource(car.image),
            contentDescription = car.name,
            modifier = Modifier.offset(x = 150.dp, y = 0.dp)
        )

        Column(
            modifier = Modifier.fillMaxHeight(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                CarInfo(car = car)
                Spacer(modifier = Modifier.height(20.dp))
                Rating(car = car)
            }

            BuyButton(car = car)
        }
    }
}

@Composable
fun BuyButton(
    modifier: Modifier = Modifier,
    car: Car
) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(40.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(vertical = 8.dp)
            .padding(start = 25.dp, end = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Column {
            Text(
                text = "${car.rentalDays} Days",
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(0.8f)
            )

            Text(
                text = "$${car.price}.00",
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.onBackground,
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Icon(
            imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground.copy(0.7f),
            modifier = Modifier.size(30.dp)
        )

    }
}

@Composable
fun Rating(
    modifier: Modifier = Modifier,
    car: Car
) {
    Column(
        modifier = modifier.padding(start = 20.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box {
                Rater(
                    image = car.recommenders[0]
                )
                Rater(
                    modifier = Modifier.padding(start = 24.dp),
                    image = car.recommenders[1]
                )
                Rater(
                    modifier = Modifier.padding(start = 48.dp),
                    image = car.recommenders[2]
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Text(
                text = car.recommendationRate.toString(),
                fontSize = 20.sp,
                color = Color.Black,
                fontWeight = FontWeight.SemiBold
            )
        }

        Text(
            text = "${car.recommendation}% Recommended",
            fontSize = 12.sp,
            color = Color.Black,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun Rater(
    modifier: Modifier = Modifier,
    image: Int
) {
    Image(
        painter = painterResource(image),
        contentDescription = null,
        modifier = modifier
            .size(30.dp)
            .clip(CircleShape)
            .border(
                color = Color.Black,
                width = 2.dp,
                shape = CircleShape
            )
    )
}

@Composable
fun CarInfo(
    modifier: Modifier = Modifier,
    car: Car
) {
    Row(
        modifier = modifier
            .padding(top = 20.dp, start = 20.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(car.logo),
            contentDescription = null,
            modifier = Modifier
                .clip(RoundedCornerShape(100.dp))
                .background(MaterialTheme.colorScheme.background)
                .padding(6.dp)
                .size(35.dp)
        )

        Spacer(modifier = Modifier.width(8.dp))

        Column {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {

                Text(
                    text = "Color:",
                    fontSize = 12.sp,
                    color = Color.Black.copy(0.8f)
                )

                Spacer(modifier = Modifier.width(4.dp))

                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .clip(CircleShape)
                        .background(car.color)
                        .border(
                            color = Color.Black,
                            width = 1.dp,
                            shape = CircleShape
                        )
                )
            }

            Text(
                text = car.name,
                fontSize = 12.sp,
                color = Color.Black,
                fontWeight = FontWeight.SemiBold
            )
        }

    }
}

//@Composable
//fun CarItem(
//    modifier: Modifier = Modifier,
//    car: Car
//) {
//
//    Box(
//        modifier = Modifier
//            .padding(horizontal = 16.dp, vertical = 8.dp)
//            .clip(RoundedCornerShape(40.dp))
//            .background(car.bgColor)
//    ){
//
//        Image(
//            painter = painterResource(car.image),
//            contentDescription = car.name,
//            modifier = Modifier.offset(x = 150.dp, y = 0.dp)
//        )
//
//        Column(
//            modifier = Modifier.fillMaxWidth(),
//            verticalArrangement = Arrangement.SpaceBetween
//        ){
//            CarInfo(car = car)
//            Spacer(modifier = Modifier.height(20.dp))
//            RatingCar(car = car)
//            Spacer(modifier = Modifier.height(20.dp))
//            BuyButton(car = car)
//        }
//
//    }
//
//}
//
//@Composable
//fun CarInfo(
//    modifier: Modifier = Modifier,
//    car: Car
//) {
//
//    Row(
//        modifier = Modifier
//            .padding(top = 20.dp, start = 20.dp),
//        verticalAlignment = Alignment.CenterVertically
//    ){
//        Image(
//            painter = painterResource(car.logo),
//            contentDescription = null,
//            modifier = Modifier
//                .clip(CircleShape)
//                .background(MaterialTheme.colorScheme.background)
//                .padding(6.dp)
//                .size(35.dp)
//        )
//
//        Spacer(modifier = Modifier.width(8.dp))
//
//        Column {
//            Row(verticalAlignment = Alignment.CenterVertically){
//
//                Text(
//                    text = "Color: ",
//                    fontSize = 12.sp,
//                    color = Color.Black.copy(0.8f)
//                )
//
//                Spacer(modifier = Modifier.width(4.dp))
//
//                Box(
//                    modifier = Modifier
//                        .size(12.dp)
//                        .clip(CircleShape)
//                        .background(car.color)
//                        .border(
//                            width = 0.5.dp,
//                            color = Color.Black,
//                            shape = CircleShape
//                        )
//                )
//
//            }
//
//            Text(
//                text = car.name,
//                fontSize = 12.sp,
//                fontWeight = FontWeight.SemiBold,
//                color = Color.Black
//            )
//        }
//    }
//
//}
//
//@Composable
//fun RatingCar(
//    modifier: Modifier = Modifier,
//    car: Car
//) {
//
//    Column(
//        modifier = modifier.padding(start = 20.dp)
//    ){
//        Row(verticalAlignment = Alignment.CenterVertically) {
//
//            Box {
//                Rater(
//                    image = car.recommenders[0]
//                )
//                Rater(
//                    modifier = Modifier.padding(start = 24.dp),
//                    image = car.recommenders[1]
//                )
//                Rater(
//                    modifier = Modifier.padding(start = 48.dp),
//                    image = car.recommenders[2]
//                )
//            }
//            Spacer(modifier = Modifier.width(10.dp))
//            Text(
//                text = car.recommendationRate.toString(),
//                fontSize = 20.sp,
//                fontWeight = FontWeight.SemiBold,
//                color = Color.Black.copy(0.8f)
//            )
//        }
//        Text(
//            text = "${car.recommendation}% Recommended",
//            fontSize = 12.sp,
//            fontWeight = FontWeight.SemiBold,
//        )
//    }
//
//}
//
//@Composable
//fun Rater(
//    modifier: Modifier = Modifier,
//    image: Int
//) {
//
//    Image(
//        painter = painterResource(image),
//        contentDescription = null,
//        modifier = modifier
//            .size(30.dp)
//            .clip(CircleShape)
//            .border(
//                width = 1.dp,
//                color = Color.Black,
//                shape = CircleShape
//            )
//    )
//
//}
//
//@Composable
//fun BuyButton(
//    modifier: Modifier = Modifier,
//    car: Car,
//    onBuyClick: () -> Unit = {}
//) {
//
//    Box(
//        modifier = modifier
//            .padding(20.dp)
//            .clip(RoundedCornerShape(100.dp))
//            .background(MaterialTheme.colorScheme.surfaceVariant)
//            .clickable{ onBuyClick() },
//        contentAlignment = Alignment.Center
//    ){
//        Row(
//            modifier = Modifier
//                .padding(horizontal = 12.dp, vertical = 6.dp),
//            verticalAlignment = Alignment.CenterVertically
//        ){
//            Column{
//                Text(
//                    text = "${car.rentalDays} day rental",
//                    fontSize = 11.sp,
//                    color = MaterialTheme.colorScheme.onBackground.copy(0.8f)
//                )
//                Text(
//                    text = "$${car.price}.00",
//                    fontSize = 18.sp,
//                    fontWeight = FontWeight.SemiBold,
//                    textAlign = TextAlign.Center,
//                    color = MaterialTheme.colorScheme.onBackground.copy(0.8f)
//                )
//
//            }
//            Spacer(modifier = Modifier.width(16.dp))
//            Icon(
//                imageVector = Icons.AutoMirrored.Default.ArrowForward,
//                contentDescription = null,
//                tint = MaterialTheme.colorScheme.onBackground.copy(0.7f),
//                modifier = Modifier
//                    .size(30.dp)
//            )
//        }
//    }
//
//}

@Preview
@Composable
private fun CarItemPreview() {
    RentalCarsUiTheme {
        Surface {

            CarItem(
                car = Car(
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
                )
            )
        }
    }
}