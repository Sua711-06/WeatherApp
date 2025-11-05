package com.suatr.weatherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MaterialTheme.colorScheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.suatr.weatherapp.ui.screens.CurrentWeather
import com.suatr.weatherapp.ui.screens.DailyForecast
import com.suatr.weatherapp.ui.theme.WeatherAppTheme
import androidx.core.splashscreen.SplashScreen
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen


class MainActivity : ComponentActivity() {
    private val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        setContent {
            WeatherAppTheme {
                DisplayUI(mainViewModel)
            }
        }
        val windowInsetsController =
            WindowCompat.getInsetsController(window, window.decorView)
        // Configure the behavior of the hidden system bars.
        windowInsetsController.systemBarsBehavior =
            WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        windowInsetsController.hide(WindowInsetsCompat.Type.systemBars())
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DisplayUI(mainViewModel: MainViewModel) {
    val navController = rememberNavController()

    Scaffold(
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                title = {
                    Box(
                        modifier = Modifier
                            .padding(top = 16.dp, bottom = 16.dp, end = 16.dp)
                            .fillMaxSize()
                            .clip(CircleShape)
                            .background(colorScheme.secondary)
                            .border(5.dp, colorScheme.tertiary, CircleShape)
                            .padding(end = 16.dp, start = 16.dp),
                        contentAlignment = Alignment.CenterStart,

                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.Start
                        ) {
                            IconButton(onClick = { /* TODO: Location action */ }) {
                                Icon(
                                    painter = painterResource(id = R.drawable.navicons_navigation),
                                    contentDescription = "Current Location",
                                    tint = colorScheme.onSecondary
                                )
                            }
                            Spacer(Modifier.weight(1f))
                            Text(
                                text = "location",
                                style = MaterialTheme.typography.bodyLarge,
                                color = colorScheme.onSecondary
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = { /* TODO: Settings action */ }, modifier = Modifier
                        .fillMaxHeight()
                        .aspectRatio(1f)){
                        Icon(
                            painter = painterResource(id = R.drawable.interfaceicons_settings),
                            contentDescription = "Settings",
                            tint = colorScheme.onSecondary,
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(16.dp)
                                .clip(CircleShape)
                                .background(colorScheme.secondary)
                                .border(5.dp, colorScheme.tertiary, CircleShape)
                                .padding(5.dp)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorScheme.primary,
                    titleContentColor = colorScheme.onSecondary,
                    navigationIconContentColor = colorScheme.onSecondary,
                ),
            )
        },
        bottomBar = {
            BottomAppBar(
                containerColor = colorScheme.primary,
                contentColor = colorScheme.onPrimary,

            ) {
                NavigationBar (
                    containerColor = colorScheme.primary,
                    contentColor = colorScheme.onPrimary
                ) {
                    val navBackStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = navBackStackEntry?.destination?.route

                    NavigationBarItem(
                        icon = {
                            Icon(
                                painter = painterResource(R.drawable.weathericons_cloudy_1_day),
                                contentDescription = "Current Weather",
                                tint = colorScheme.onPrimary
                            )
                        },
                        label = { Text("Current") },
                        selected = currentRoute == "current",
                        onClick = { navController.navigate("current") }
                    )

                    NavigationBarItem(
                        icon = {
                            Icon(
                                painter = painterResource(R.drawable.interfaceicons_chart_line),
                                contentDescription = "Daily Forecast",
                                tint = colorScheme.onPrimary
                            )
                        },
                        label = { Text("Forecast") },
                        selected = currentRoute == "forecast",
                        onClick = { navController.navigate("forecast") }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(navController = navController, startDestination = "current", modifier = androidx.compose.ui.Modifier.padding(
            innerPadding
        )) {
            composable("current") {
                CurrentWeather(navController = navController, mainViewModel = mainViewModel)
            }
            composable("forecast") {
                DailyForecast(navController = navController, mainViewModel = mainViewModel)
            }
        }
    }
}
