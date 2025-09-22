package com.suatr.weatherapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.suatr.weatherapp.R
import java.time.LocalTime


enum class WeatherCondition {
    CLEAR, CLOUDY, RAINY, WINDY
}
data class WeatherData(var temperature: Int, var condition: WeatherCondition)

@Composable
fun getWeatherIcon(condition: WeatherCondition): Int {
    var icon = 0
    val time = LocalTime.now()
    if (time.hour in 6..18) {
        icon = when (condition) {
            WeatherCondition.CLEAR -> R.drawable.weathericons_clear_day
            WeatherCondition.CLOUDY -> R.drawable.weathericons_cloudy_1_day
            WeatherCondition.RAINY -> R.drawable.weathericons_rainy_2_day
            WeatherCondition.WINDY -> R.drawable.weathericons_wind
        }
    } else {
        icon = when (condition) {
            WeatherCondition.CLEAR -> R.drawable.weathericons_clear_night
            WeatherCondition.CLOUDY -> R.drawable.weathericons_cloudy_1_night
            WeatherCondition.RAINY -> R.drawable.weathericons_rainy_2_night
            WeatherCondition.WINDY -> R.drawable.weathericons_wind
        }
    }

    return icon
}

@Composable
fun CurrentWeatherScreen(navController: NavController) {
    val colorScheme = MaterialTheme.colorScheme

    //region mainInfoBox
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(colorScheme.primary, shape = RoundedCornerShape(32.dp))
            .border(5.dp, colorScheme.tertiary, RoundedCornerShape(32.dp))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Image( //TODO: fix cropping of weather icons
                painter = painterResource(id = getWeatherIcon(WeatherCondition.RAINY)), // Example usage
                contentDescription = "Weather display",
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .fillMaxWidth()
                    .padding(bottom = 16.dp)
                    .aspectRatio(1f)
            )
            Text(
                text = "24" + "°C",
                style = MaterialTheme.typography.titleLarge,
                color = colorScheme.onSecondary,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
            )

            //region HourlyTracker
            Box(
                modifier = Modifier
                    .padding(top = 16.dp)
                    .fillMaxWidth()
                    .background(colorScheme.secondary, shape = RoundedCornerShape(32.dp))
                    .border(5.dp, colorScheme.tertiary, RoundedCornerShape(32.dp))
            ){
                Column (
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "Hourly Tracker",
                        style = MaterialTheme.typography.bodyLarge,
                        color = colorScheme.onSecondary,
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                    )
                }
            }
            //endregion
        }
    }
    //endregion
}
