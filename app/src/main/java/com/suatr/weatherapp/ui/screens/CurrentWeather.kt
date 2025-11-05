package com.suatr.weatherapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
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
fun CurrentWeather(mainViewModel: MainViewModel) {
    val weather by mainViewModel.weather.collectAsState()

    weather?.let { weatherData ->
        //region mainInfoBox
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .background(colorScheme.primary, shape = RoundedCornerShape(32.dp))
                .border(5.dp, colorScheme.tertiary, RoundedCornerShape(32.dp))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Image(
                    painter = rememberAsyncImagePainter("https:${weatherData.current.condition.icon}"),
                    contentDescription = "Weather display",
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                        .aspectRatio(1f)
                )
                Text(
                    text = "${weatherData.current.temp_c}°C",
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
                        Spacer(modifier = Modifier.weight(1f))

                    }
                }
                //endregion
            }
        }
        //endregion
    }
}
