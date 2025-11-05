package com.suatr.weatherapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.suatr.weatherapp.MainViewModel

@Composable
fun DailyForecast(mainViewModel: MainViewModel) {
    val weather by mainViewModel.weather.collectAsState()

    weather?.let { weatherData ->
        LazyColumn(modifier = Modifier.padding(16.dp)) {
            items(weatherData.forecast.forecastday) { forecast ->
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
                        Text(text = forecast.date)
                        Image( //TODO: fix cropping of weather icons
                            painter = rememberAsyncImagePainter("https:${forecast.day.condition.icon}"),
                            contentDescription = "Weather display",
                            modifier = Modifier
                                .align(Alignment.CenterHorizontally)
                                .fillMaxWidth()
                                .padding(bottom = 16.dp)
                                .aspectRatio(1f)
                        )
                        Text(text = "High: ${forecast.day.maxtemp_c}°C, Low: ${forecast.day.mintemp_c}°C")
                        Text(text = "Condition: ${forecast.day.condition.text}")
                        Text(text = "Precipitation: ${forecast.day.totalprecip_mm}mm with ${forecast.day.daily_chance_of_rain}% probability")
                        Text(text = "Wind: ${forecast.day.maxwind_kph} km/h")
                        Text(text = "Humidity: ${forecast.day.avghumidity}%")
                    }
                }
                //endregion
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}
