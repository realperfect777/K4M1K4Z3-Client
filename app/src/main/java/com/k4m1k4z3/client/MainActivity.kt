
package com.k4m1k4z3.client

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import kotlinx.coroutines.delay

private val Background = Color(0xFF08090D)
private val Surface = Color(0xFF151925)
private val Accent = Color(0xFF397EF5)
private val TextMain = Color(0xFFE8ECF5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ClientApp() }
    }
}

@Composable
fun ClientApp() {
    var screen by remember { mutableStateOf("welcome") }

    MaterialTheme {
        when (screen) {
            "welcome" -> WelcomeScreen(
                onPlay = { screen = "home" },
                onSettings = { screen = "settings" }
            )
            "home" -> HomeScreen(
                onBack = { screen = "welcome" },
                onSettings = { screen = "settings" }
            )
            else -> SettingsScreen(onBack = { screen = "welcome" })
        }
    }
}

@Composable
fun WelcomeScreen(
    onPlay: () -> Unit,
    onSettings: () -> Unit
) {
    var loading by remember { mutableStateOf(true) }
    var message by remember { mutableStateOf("Initializing K4M1K4Z3 CLIENT...") }
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(500)
        visible = true
        message = "Loading resources..."
        delay(1000)
        message = "Preparing interface..."
        delay(1000)
        message = "Welcome to K4M1K4Z3"
        delay(700)
        loading = false
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(
                id = com.k4m1k4z3.client.R.drawable.welcome_bg
            ),
            contentDescription = "Minecraft background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.58f))
        )

        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(tween(1000))
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    "K4M1K4Z3",
                    color = Color.White,
                    fontSize = 38.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = 4.sp
                )

                Text(
                    "CLIENT",
                    color = Accent,
                    fontSize = 15.sp,
                    letterSpacing = 8.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(55.dp))

                if (loading) {
                    CircularProgressIndicator(
                        color = Accent,
                        strokeWidth = 3.dp,
                        modifier = Modifier.size(35.dp)
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text(
                        message,
                        color = Color.White,
                        fontSize = 12.sp
                    )
                } else {
                    Button(
                        onClick = onPlay,
                        modifier = Modifier.fillMaxWidth(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Accent
                        ),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(
                            "PLAY",
                            modifier = Modifier.padding(8.dp),
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedButton(
                        onClick = onSettings,
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.5f))
                    ) {
                        Text(
                            "SETTINGS",
                            modifier = Modifier.padding(8.dp),
                            color = Color.White
                        )
                    }
                }
            }
        }

        Text(
            "K4M1K4Z3 CLIENT • BETA",
            color = Color.White.copy(alpha = 0.65f),
            fontSize = 10.sp,
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(18.dp)
        )
    }
}

@Composable
fun HomeScreen(
    onBack: () -> Unit,
    onSettings: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "K4M1K4Z3",
            color = TextMain,
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold
        )

        Text("CLIENT PANEL", color = Accent)

        Spacer(modifier = Modifier.height(35.dp))

        Button(
            onClick = onSettings,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("SETTINGS")
        }

        Spacer(modifier = Modifier.height(12.dp))

        OutlinedButton(onClick = onBack) {
            Text("BACK")
        }
    }
}

@Composable
fun SettingsScreen(onBack: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Background)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "SETTINGS",
            color = TextMain,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            "K4M1K4Z3 CLIENT BETA",
            color = Accent
        )

        Spacer(modifier = Modifier.height(25.dp))

        OutlinedButton(onClick = onBack) {
            Text("BACK")
        }
    }
}
