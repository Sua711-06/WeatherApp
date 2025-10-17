package com.suatr.weatherapp

import androidx.lifecycle.ViewModel
import com.suatr.weatherapp.models.Current
import com.suatr.weatherapp.models.Forecast
import com.suatr.weatherapp.models.Weather

class MainViewModel : ViewModel() {
    lateinit var weather: Weather

    init {
        loadWeather()
    }

    fun getWeatherImage(condition: String): Int {
        when (condition) {
            "Sunny" -> {
                return R.drawable.weathericons_clear_day
            }
            "Cloudy" -> {
                return R.drawable.weathericons_cloudy
            }
            "Rainy" -> {
                return R.drawable.weathericons_rainy_3
            }
            else -> {
                return R.drawable.interfaceicons_link_break
            }
        }
    }

    private fun loadWeather() {
        val current = Current(
            weatherImage = getWeatherImage("Sunny"),
            condition = "Sunny",
            temperature = 25,
            precipitationType = "None",
            precipitationAmount = 0.0,
            windDirection = "SW",
            windSpeed = 15
        )

        val forecast = listOf(
            Forecast(
                date = "Tomorrow",
                weatherImage = getWeatherImage("Rainy"),
                tempHigh = 22,
                tempLow = 18,
                condition = "Rainy",
                precipitationType = "Rain",
                precipitationAmount = 5.0,
                precipitationProbability = 80,
                windDirection = "NE",
                windSpeed = 20,
                humidity = 70
            ),
            Forecast(
                date = "Day after tomorrow",
                weatherImage = getWeatherImage("Cloudy"),
                tempHigh = 24,
                tempLow = 20,
                condition = "Cloudy",
                precipitationType = "None",
                precipitationAmount = 0.0,
                precipitationProbability = 20,
                windDirection = "S",
                windSpeed = 10,
                humidity = 60
            ),
            Forecast(
                date = "In 3 days",
                weatherImage = getWeatherImage("Partly Cloudy"),
                tempHigh = 26,
                tempLow = 21,
                condition = "Partly Cloudy",
                precipitationType = "None",
                precipitationAmount = 0.0,
                precipitationProbability = 10,
                windDirection = "W",
                windSpeed = 12,
                humidity = 55
            )
        )

        weather = Weather(current = current, forecast = forecast)
    }
}
