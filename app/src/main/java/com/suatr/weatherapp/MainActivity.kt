package com.suatr.weatherapp

import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.annotation.RequiresApi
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.suatr.weatherapp.ui.theme.WeatherAppTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.sp
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.format.DateTimeFormatter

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
    }
}

enum class WeatherCondition {
    CLEAR, CLOUDY, RAINY, WINDY
}
data class WeatherData(var temperature: Int, var condition: WeatherCondition)

@Composable
fun getWeatherIcon(condition: WeatherCondition): Int {
    var icon = 0
    val time = LocalTime.now()
    if (time.hour in 6..18) {
        icon = when (condition) {
            WeatherCondition.CLEAR -> R.drawable.weathericons_clear_day
            WeatherCondition.CLOUDY -> R.drawable.weathericons_cloudy_1_day
            WeatherCondition.RAINY -> R.drawable.weathericons_rainy_2_day
            WeatherCondition.WINDY -> R.drawable.weathericons_wind
        }
    } else {
        icon = when (condition) {
            WeatherCondition.CLEAR -> R.drawable.weathericons_clear_night
            WeatherCondition.CLOUDY -> R.drawable.weathericons_cloudy_1_night
            WeatherCondition.RAINY -> R.drawable.weathericons_rainy_2_night
            WeatherCondition.WINDY -> R.drawable.weathericons_wind
        }
    }

    return icon
}

@Composable
fun App() {
    val colorScheme = MaterialTheme.colorScheme

    Scaffold (
        topBar = {
            val colorScheme = MaterialTheme.colorScheme
            val user = "User"
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(100.dp)
                    .background(colorScheme.primary)
                    .padding(top = 32.dp, bottom = 16.dp, start = 16.dp, end = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.interfaceicons_settings_future),
                    contentDescription = "Settings Icon",
                    modifier = Modifier
                        .align(Alignment.CenterVertically)
                        .padding(8.dp)
                        .fillMaxHeight()
                        .aspectRatio(1f)
                        .background(color = colorScheme.secondary, shape = CircleShape)
                        .drawBehind {
                            drawCircle(
                                color = colorScheme.tertiary,
                                style = Stroke(width = 5.dp.toPx()),
                                radius = size.width / 2 + 5.dp.toPx() / 2
                            )
                        }
                )
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = "Hello, $user",
                    style = MaterialTheme.typography.titleLarge,
                    color = colorScheme.onPrimary,
                    modifier = Modifier.padding(end = 8.dp)
                )
                Image(
                    painter = painterResource(id = R.drawable.usericons_user_circle),
                    contentDescription = "Settings Icon",
                    modifier = Modifier
                        .align(Alignment.CenterVertically)
                        .padding(8.dp)
                        .fillMaxHeight()
                        .aspectRatio(1f)
                        .background(color = colorScheme.secondary, shape = CircleShape)
                        .drawBehind {
                            drawCircle(
                                color = colorScheme.tertiary,
                                style = Stroke(width = 5.dp.toPx()),
                                radius = size.width / 2 + 5.dp.toPx() / 2
                            )
                        }
                )
            }
        },
        bottomBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
                    .background(colorScheme.primary)
                    .padding(bottom = 50.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Column() {
                    Text(text = "Home")
                    Image(
                        painter = painterResource(id = R.drawable.calendaricons_alarm),
                        contentDescription = "Home button",
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .fillMaxHeight()
                            .aspectRatio(1f)
                            .background(color = colorScheme.secondary, shape = RoundedCornerShape(10))
                            .drawBehind {
                                drawRoundRect(
                                    color = colorScheme.tertiary,
                                    style = Stroke(width = 5.dp.toPx()),
                                    cornerRadius = CornerRadius(10.dp.toPx()),
                                    topLeft = Offset(-5f, -5f),
                                    size = Size(size.width + 5, size.height + 5),
                                )
                            }
                    )
                }
                Column() {
                    Text(text = "Forecast")
                    Image(
                        painter = painterResource(id = R.drawable.calendaricons_calendar_days),
                        contentDescription = "Settings Icon",
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .fillMaxHeight()
                            .aspectRatio(1f)
                            .background(colorScheme.secondary, shape = RoundedCornerShape(10))
                            .drawBehind{
                                drawRoundRect(
                                    color = colorScheme.tertiary,
                                    style = Stroke(width = 5.dp.toPx()),
                                    cornerRadius = CornerRadius(10.dp.toPx()),
                                    topLeft = Offset(-5f, -5f),
                                    size = Size(size.width + 5, size.height + 5),
                                )
                            }
                    )
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = innerPadding.calculateTopPadding() + 16.dp, bottom = innerPadding.calculateBottomPadding() + 16.dp, start = 16.dp, end = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            //region locationBar
            Box(
                modifier = Modifier
                    .height(64.dp)
                    .fillMaxWidth()
                    .clip(CircleShape)
                    .background(colorScheme.primary)
                    .border(5.dp, colorScheme.tertiary, CircleShape)
            ) {
                Row (modifier = Modifier.padding(start = 24.dp, end = 24.dp)) {
                    Image(
                        painter = painterResource(id = R.drawable.navicons_navigation),
                        contentDescription = "Settings Icon",
                        modifier = Modifier
                            .align(Alignment.CenterVertically)
                            .fillMaxHeight()
                    )
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = "location",
                        style = MaterialTheme.typography.bodyLarge,
                        color = colorScheme.onSecondary,
                        modifier = Modifier.align(Alignment.CenterVertically)
                    )
                }
            }
            //endregion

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
                    Image( //TODO: fix cropping of weather icons
                        painter = painterResource(id = getWeatherIcon(WeatherCondition.CLEAR)),
                        contentDescription = "Weather display",
                        modifier = Modifier
                            .align(Alignment.CenterHorizontally)
                            .fillMaxWidth()
                            .padding(bottom = 16.dp)
                            .aspectRatio(1.3f)
                    )
                    Text(
                        text = "24" + "°C",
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
                        }


                    }
                    //endregion
                }
            }
            //endregion
        }
    }
}