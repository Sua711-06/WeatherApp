package com.suatr.weatherapp

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.util.Log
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import com.suatr.weatherapp.ui.screens.CurrentWeather
import com.suatr.weatherapp.ui.screens.DailyForecast
import com.suatr.weatherapp.ui.theme.WeatherAppTheme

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

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun GetLocation(mainViewModel: MainViewModel) {
    // Remember the permission state(asking for Fine location)
    val permissionState = rememberPermissionState(Manifest.permission.ACCESS_FINE_LOCATION)

    if (permissionState.status.isGranted) {
        Log.i("TESTING", "Hurray, permission granted!")

        // Get Location
        val currentContext = LocalContext.current
        val fusedLocationClient = LocationServices.getFusedLocationProviderClient(currentContext)

        if (ContextCompat.checkSelfPermission(
                currentContext,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED)
        {
            val cancellationTokenSource = CancellationTokenSource()

            Log.i("TESTING", "Requesting location...")

            fusedLocationClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, cancellationTokenSource.token)
                .addOnSuccessListener { location ->
                    if (location != null) {
                        mainViewModel.getWeather(location.latitude, location.longitude)
                        Log.i("TESTING", "Success: ${location.latitude} ${location.longitude}")

                    }
                    else {
                        Log.i("TESTING", "Problem encountered: Location returned null")
                    }
                }
        }
    }
    else {
        // Run a side-effect (coroutine) to get permission. The permission popup.
        LaunchedEffect(permissionState){
            permissionState.launchPermissionRequest()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DisplayUI(mainViewModel: MainViewModel) {
    GetLocation(mainViewModel = mainViewModel)
    val navController = rememberNavController()
    val weather by mainViewModel.weather.collectAsState()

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
                                text = weather?.location?.name ?: "Loading...",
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
        NavHost(navController = navController, startDestination = "current", modifier = Modifier.padding(
            innerPadding
        )) {
            composable("current") {
                CurrentWeather(mainViewModel = mainViewModel)
            }
            composable("forecast") {
                DailyForecast(mainViewModel = mainViewModel)
            }
        }
    }
}
