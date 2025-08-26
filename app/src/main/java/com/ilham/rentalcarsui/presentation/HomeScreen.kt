package com.ilham.rentalcarsui.presentation

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ilham.rentalcarsui.R
import com.ilham.rentalcarsui.domain.Car
import com.ilham.rentalcarsui.presentation.component.CarList
import com.ilham.rentalcarsui.presentation.component.Pager
import com.ilham.rentalcarsui.ui.component.BottomBar
import com.ilham.rentalcarsui.ui.component.TopBar
import com.ilham.rentalcarsui.ui.theme.Blur
import com.ilham.rentalcarsui.ui.theme.Primary
import com.ilham.rentalcarsui.ui.theme.RentalCarsUiTheme
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.HazeStyle
import dev.chrisbanes.haze.haze
import dev.chrisbanes.haze.hazeChild

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
) {

    val hazeState = remember { HazeState() }
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(
        state = rememberTopAppBarState()
    )


    val car = Car(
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

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection)
            .background(MaterialTheme.colorScheme.background),
        containerColor = Color.Transparent,
        topBar = {
            Column {
                TopBar(
                    modifier = Modifier
                        .hazeChild(hazeState),
                    scrollBehavior = scrollBehavior
                )
                Pager(
                    modifier = Modifier
                        .fillMaxWidth()
                        .hazeChild(state = hazeState)
                )
            }
        }
    ){ paddingValues ->

        Box(
            modifier = modifier
        ) {
            CarList(
                modifier = Modifier
                    .fillMaxSize()
                    .haze(
                        state = hazeState,
                        style = HazeStyle(
                            blurRadius = 13.dp, tint = Blur
                        )
                    ),
                paddingValues = paddingValues
            )

            BottomBar(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 26.dp)
                    .align(Alignment.BottomStart)
                    .padding(bottom = 48.dp)
                    .hazeChild(
                        state = hazeState,
                        shape = RoundedCornerShape(26.dp)
                    )
            )

        }

    }

}

@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
private fun HomeScreenPreview() {
    RentalCarsUiTheme {
        Surface {
            HomeScreen(
//                car = Car(
//                    name = "Ferrari SF90 Stradale",
//                    image = R.drawable.ferrary_car,
//                    color = Color.Red,
//                    logo = R.drawable.ferrary_logo,
//                    recommendation = 97,
//                    recommendationRate = 4.8f,
//                    rentalDays = 7,
//                    price = 759,
//                    recommenders = listOf(
//                        R.drawable.m2, R.drawable.w1, R.drawable.w2
//                    ),
//                    bgColor = Primary
//                )
            )
        }
    }
}