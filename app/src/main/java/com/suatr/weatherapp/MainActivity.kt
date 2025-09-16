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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.GenericShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.suatr.weatherapp.ui.theme.WeatherAppTheme
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.layout.ContentScale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WeatherAppTheme {
                Surface (modifier = Modifier.fillMaxSize()) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        HeaderNav(msg = Message("User", "This is the main content area."))
                        Body(icon = R.drawable.weathericons_cloudy_1_day)
                        Spacer(modifier = Modifier.weight(1f)) // Pushes FooterNav to the bottom
                        FooterNav(msg = Message("App Header", "This is the main content area."))
                    }
                }
            }
        }
    }
}

data class Message(val header: String, val body: String)



@Composable
fun HeaderNav(msg: Message){
    val colorScheme = MaterialTheme.colorScheme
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
            text = "Hello, " + msg.header,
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
}

@Composable
fun Body(icon: Int, temp: String = "24", aspectR: Float = 1.3f){
    val colorScheme = MaterialTheme.colorScheme
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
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
                .padding(top = 16.dp)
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
                    painter = painterResource(id = icon),
                    contentDescription = "Weather display",
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .fillMaxWidth()
                        .padding(bottom = 16.dp)
                        .aspectRatio(aspectR)
                )
                Text(
                    text = temp + "°C",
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

@Composable
fun FooterNav(msg: Message){ // msg parameter might not be needed if it's static
    val colorScheme = MaterialTheme.colorScheme
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(colorScheme.primary)
            .padding(top = 16.dp, bottom = 64.dp, start = 16.dp, end = 16.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = "Footer Navigation",
            style = MaterialTheme.typography.bodyMedium,
            color = colorScheme.onPrimary
        )
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    WeatherAppTheme {
        Column(modifier = Modifier.fillMaxSize()) {
            HeaderNav(msg = Message("Preview Header", "Preview Body Content"))
            Body(icon = R.drawable.weathericons_cloudy_1_day)
            Spacer(modifier = Modifier.weight(1f))
            FooterNav(msg = Message("Preview Header", "Preview Body Content"))
        }
    }
}
