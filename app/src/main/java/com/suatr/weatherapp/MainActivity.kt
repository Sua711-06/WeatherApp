package com.suatr.weatherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.suatr.weatherapp.ui.theme.WeatherAppTheme
import com.suatr.weatherapp.R

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            WeatherAppTheme {
                Surface (modifier = Modifier.fillMaxWidth()) {
                    TestColumn(Message("hello","World"))
                }
            }
        }
    }
}

data class Message(val header: String, val body: String)


@Preview
@Composable
fun PreviewTestColumn() {
    WeatherAppTheme {
        Surface {
            TestColumn(Message("hello","World"))
        }
    }
}

@Composable
fun TestColumn(msg: Message){
    Row(modifier = Modifier.background(color = MaterialTheme.colorScheme.primary).padding(top=24.dp, start = 16.dp, end = 16.dp, bottom = 8.dp)) {

        Image(
            painter = painterResource(id = R.drawable.testpic),
            contentDescription = "test",
            modifier = Modifier
                .requiredSize(40.dp)
                .clip(CircleShape)
                .border(1.5.dp, MaterialTheme.colorScheme.secondary, CircleShape)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Column {
            Text(text=msg.header, color = MaterialTheme.colorScheme.secondary)
            Spacer(modifier = Modifier.width(4.dp))
            Text(text=msg.body)
        }
    }

}
