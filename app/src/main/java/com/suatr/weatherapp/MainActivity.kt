package com.suatr.weatherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.suatr.weatherapp.ui.theme.WeatherAppTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton // Added for TopAppBar icons
import androidx.compose.material3.ExperimentalMaterial3Api // Added for TopAppBar
import androidx.compose.material3.TopAppBar // Added for TopAppBar
import androidx.compose.material3.TopAppBarDefaults // Added for TopAppBar colors
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import java.time.LocalTime
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.suatr.weatherapp.ui.screens.CurrentWeatherScreen
import com.suatr.weatherapp.ui.screens.DailyForecastScreen


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WeatherAppTheme {
                Surface (modifier = Modifier.fillMaxSize()) {
                    App()
                }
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



@Composable
fun IconButton(paddings: PaddingValues = PaddingValues(0.dp), icon: Int, text: String? = null, onClick: () -> Unit, doBackground: Boolean = true) {
    val colorScheme = MaterialTheme.colorScheme
    Box(modifier = if(doBackground){
        Modifier
            .padding(paddings)
            .fillMaxHeight()
            .background(color = colorScheme.secondary, shape = CircleShape)
            .drawBehind {
                drawCircle(
                    color = colorScheme.tertiary,
                    style = Stroke(width = 5.dp.toPx()),
                    radius = size.width / 2,
                )
            }
    } else {
        Modifier
            .padding(paddings)
            .fillMaxHeight()
    }

    ) {
        Column {
            if (text != null){
                Text(
                    text = text,
                    style = MaterialTheme.typography.labelSmall,
                    color = colorScheme.onSecondary,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(start = 8.dp, end = 8.dp)
                )
            }

            Image(
                painter = painterResource(id = icon),
                contentDescription = "Button Icon",
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(8.dp)
                    .fillMaxHeight()
                    .aspectRatio(1f)
            )
        }

    }
}
@OptIn(ExperimentalMaterial3Api::class) // Added for TopAppBar
@Composable
fun App() {
    val colorScheme = MaterialTheme.colorScheme
    val navController = rememberNavController()

    Scaffold (
        topBar = {
            TopAppBar(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp),
                title = {
                    Box( // This is the styled "locationBar"
                        modifier = Modifier
                            .padding(top = 40.dp, bottom = 16.dp, end = 16.dp)
                            .fillMaxSize()
                            .clip(CircleShape)
                            .border(5.dp, colorScheme.tertiary, CircleShape)
                            .padding(end = 16.dp, start = 16.dp),
                        contentAlignment = Alignment.CenterStart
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
                    IconButton(paddings = PaddingValues(top = 40.dp, bottom = 16.dp, start = 16.dp, end = 16.dp), icon = R.drawable.interfaceicons_settings, onClick = { /* TODO: Settings action */ })

                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colorScheme.primary,
                    titleContentColor = colorScheme.onSecondary,
                    navigationIconContentColor = colorScheme.onSecondary,
                ),
            )
        },
        bottomBar = {
            NavigationBar(
                modifier = Modifier.height(100.dp),
                containerColor = colorScheme.primary
            ) {
                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                NavigationBarItem(
                    selected = currentDestination?.route == "currentWeather",
                    onClick = { navController.navigate("currentWeather") { launchSingleTop = true; restoreState = true } },
                    icon = { Icon(painterResource(id = R.drawable.calendaricons_alarm), contentDescription = "Home") },
                    label = { Text("Home") }
                )
                NavigationBarItem(
                    selected = currentDestination?.route == "dailyForecast",
                    onClick = { navController.navigate("dailyForecast") { launchSingleTop = true; restoreState = true } },
                    icon = { Icon(painterResource(id = R.drawable.calendaricons_calendar_days), contentDescription = "Forecast") },
                    label = { Text("Forecast") }
                )
                NavigationBarItem(
                    selected = false, // TODO: Implement navigation and selection state
                    onClick = { /* TODO: Implement navigation */ },
                    icon = { Icon(painterResource(id = R.drawable.interfaceicons_chart_pie), contentDescription = "Extra") },
                    label = { Text("Extra") }
                )
                NavigationBarItem(
                    selected = false, // TODO: Implement navigation and selection state
                    onClick = { /* TODO: Implement navigation */ },
                    icon = { Icon(painterResource(id = R.drawable.interfaceicons_radar), contentDescription = "Radar") },
                    label = { Text("Radar") }
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "currentWeather",
            modifier = Modifier
                .padding(innerPadding) // Apply padding from Scaffold
                .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 16.dp) // Original outer padding
        ) {
            composable("currentWeather") {
                CurrentWeatherScreen(navController = navController)
            }
            composable("dailyForecast") {
                DailyForecastScreen(navController = navController)
            }
        }
    }
}
