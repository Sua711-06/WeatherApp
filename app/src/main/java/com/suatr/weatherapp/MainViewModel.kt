package com.suatr.weatherapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.suatr.weatherapp.models.Weather
import com.suatr.weatherapp.services.WeatherService
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainViewModel : ViewModel() {
    private val _weather = MutableStateFlow<Weather?>(null)
    val weather = _weather.asStateFlow()

    val retrofit = Retrofit.Builder()
        .baseUrl("https://api.weatherapi.com")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val weatherService: WeatherService = retrofit.create(WeatherService::class.java)

    init {
        viewModelScope.launch {
            val weather = weatherService.getWeather(apiKey = "7cc626bca9a1402287f163419250511", location = "40.7128,-74.0060", days = 7)
            _weather.value = weather
        }
    }
    fun getWeather() {
        viewModelScope.launch {
            val weather = weatherService.getWeather(apiKey = "7cc626bca9a1402287f163419250511", location = "40.7128,-74.0060", days = 7)
            _weather.value = weather
        }
    }


}
