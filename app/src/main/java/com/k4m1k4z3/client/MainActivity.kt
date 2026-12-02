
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
    var progress by remember { mutableFloatStateOf(0f) }
    var messageIndex by remember { mutableIntStateOf(0) }

    val messages = listOf(
        "Cargando la experiencia...",
        "Preparando los módulos...",
        "Conectando al cliente...",
        "Siempre un paso adelante...",
        "K4M1K4Z3 está listo."
    )

    LaunchedEffect(Unit) {
        for (i in messages.indices) {
            messageIndex = i
            progress = (i + 1) / messages.size.toFloat()
            delay(1200)
        }
        loading = false
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(R.drawable.welcome_bg),
            contentDescription = "Minecraft background",
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            Modifier.fillMaxSize()
                .background(Color.Black.copy(alpha = 0.58f))
        )

        Column(
            modifier = Modifier.fillMaxSize().padding(25.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text("♛", color = Color.White, fontSize = 55.sp)

            Text(
                "K4",
                color = Color.White,
                fontSize = 85.sp,
                fontWeight = FontWeight.Black
            )

            Text(
                "K4M1K4Z3",
                color = Color.White,
                fontSize = 34.sp,
                fontWeight = FontWeight.Black
            )

            Text(
                "CLIENT",
                color = Accent,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 8.sp
            )

            Spacer(Modifier.height(45.dp))

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier.fillMaxWidth().height(9.dp),
                color = Accent,
                trackColor = Color.DarkGray
            )

            Spacer(Modifier.height(10.dp))

            Text(
                "${(progress * 100).toInt()}%",
                color = Color.White,
                modifier = Modifier.align(Alignment.End)
            )

            Spacer(Modifier.height(25.dp))

            Text(
                "ARE YOU READY?",
                color = Color.White,
                fontSize = 21.sp,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(Modifier.height(15.dp))

            AnimatedContent(
                targetState = messageIndex,
                label = "Loading messages"
            ) { index ->
                Text(
                    "> ${messages[index]}",
                    color = Color.LightGray,
                    fontSize = 14.sp
                )
            }

            Spacer(Modifier.height(35.dp))

            if (!loading) {
                Button(
                    onClick = onPlay,
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF252832)
                    )
                ) {
                    Text("INICIO / JUGAR", modifier = Modifier.padding(9.dp))
                }

                Spacer(Modifier.height(10.dp))

                OutlinedButton(
                    onClick = onSettings,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("AJUSTES", color = Color.White)
                }
            }
        }
    }
}

@Composable
fun HomeScreen(
    onBack: () -> Unit,
    onSettings: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("K4M1K4Z3 CLIENT", color = Color.White)

        Button(onClick = onSettings) {
            Text("AJUSTES")
        }

        Button(onClick = onBack) {
            Text("VOLVER")
        }
    }
}

@Composable
fun SettingsScreen(
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("AJUSTES", color = Color.White)

        Button(onClick = onBack) {
            Text("VOLVER")
        }
    }
}