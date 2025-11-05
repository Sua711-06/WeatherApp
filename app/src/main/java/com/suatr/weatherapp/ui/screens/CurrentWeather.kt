package com.suatr.weatherapp.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import com.patrykandpatrick.vico.compose.axis.horizontal.rememberBottomAxis
import com.patrykandpatrick.vico.compose.axis.vertical.rememberStartAxis
import com.patrykandpatrick.vico.compose.chart.Chart
import com.patrykandpatrick.vico.compose.chart.line.lineChart
import com.patrykandpatrick.vico.core.entry.entryModelOf
import com.suatr.weatherapp.MainViewModel
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import kotlin.math.roundToInt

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
                        .aspectRatio(2f)
                )
                Text(
                    text = "${weatherData.current.temp_c}°C (${weatherData.current.feelslike_c}°C)\nWind: ${weatherData.current.wind_kph}km/h\nHumidity: ${weatherData.current.humidity}%",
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

                        val currentHour = LocalDateTime.now().hour
                        val hourlyForecasts = weatherData.forecast.forecastday.first().hour
                            .filter { it.time.split(" ")[1].split(":")[0].toInt() >= currentHour }

                        val chartEntryModel = entryModelOf(
                            *hourlyForecasts.mapIndexed { index, hour ->
                                index to hour.temp_c.roundToInt()
                            }.toTypedArray()
                        )
                        
                        val timeFormatter = DateTimeFormatter.ofPattern("h a")

                        Chart(
                            chart = lineChart(),
                            model = chartEntryModel,
                            startAxis = rememberStartAxis(
                                title = "Temp (°C)"
                            ),
                            bottomAxis = rememberBottomAxis(
                                title = "Time",
                                valueFormatter = { value, _ ->
                                    val timeString = hourlyForecasts[value.toInt()].time.split(" ")[1]
                                    val time = LocalTime.parse(timeString)
                                    time.format(timeFormatter)
                                }
                            ),
                            modifier = Modifier.height(200.dp)
                        )
                    }
                }
                //endregion
            }
        }
        //endregion
    }
}