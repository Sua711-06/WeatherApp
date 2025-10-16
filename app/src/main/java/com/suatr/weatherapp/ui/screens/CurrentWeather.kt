package com.suatr.weatherapp.ui.screens

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import com.suatr.weatherapp.MainViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CurrentWeather(mainViewModel: MainViewModel) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Current Weather")
                }
            )
        }
    ) { innerPadding ->
        Text(text = "Current Weather")

    }
}