package com.suatr.weatherapp.models

data class Weather(
    val current: Current,
    val forecast: List<Forecast>
)

data class Current(
    val weatherImage: Int,
    val condition: String,
    val temperature: Int,
    val precipitationType: String,
    val precipitationAmount: Double,
    val windDirection: String,
    val windSpeed: Int
)

data class Forecast(
    val date: String,
    val weatherImage: Int,
    val tempHigh: Int,
    val tempLow: Int,
    val condition: String,
    val precipitationType: String,
    val precipitationAmount: Double,
    val precipitationProbability: Int,
    val windDirection: String,
    val windSpeed: Int,
    val humidity: Int
)
