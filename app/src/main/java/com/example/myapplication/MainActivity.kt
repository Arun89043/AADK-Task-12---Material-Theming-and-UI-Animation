package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                AnimatedThemeApp()
            }
        }
    }
}

@Composable
fun AnimatedThemeApp() {

    var darkMode by remember { mutableStateOf(false) }
    var showCard by remember { mutableStateOf(true) }

    val backgroundColor by animateColorAsState(
        targetValue = if (darkMode) Color(0xFF121212) else Color(0xFFF5F5F5),
        animationSpec = tween(800),
        label = ""
    )

    val textColor by animateColorAsState(
        targetValue = if (darkMode) Color.White else Color.Black,
        animationSpec = tween(800),
        label = ""
    )

    val cardElevation by animateDpAsState(
        targetValue = if (darkMode) 12.dp else 4.dp,
        animationSpec = tween(
            durationMillis = 700,
            easing = FastOutSlowInEasing
        ),
        label = ""
    )

    Scaffold(
        modifier = Modifier.fillMaxSize()
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(backgroundColor)
                .padding(paddingValues)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Session 12 Task",
                fontSize = 30.sp,
                color = textColor
            )

            Spacer(modifier = Modifier.height(25.dp))

            Switch(
                checked = darkMode,
                onCheckedChange = { darkMode = it }
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = if (darkMode) "Dark Theme Enabled" else "Light Theme Enabled",
                color = textColor
            )

            Spacer(modifier = Modifier.height(25.dp))

            Button(
                onClick = { showCard = !showCard },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (darkMode) Color.Gray else MaterialTheme.colorScheme.primary
                )
            ) {
                Text("Show / Hide Card")
            }

            Spacer(modifier = Modifier.height(25.dp))

            AnimatedVisibility(
                visible = showCard,
                enter = fadeIn() + slideInVertically(),
                exit = fadeOut() + slideOutVertically()
            ) {

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(20.dp)),
                ) {
                    Column(
                        modifier = Modifier
                            .background(
                                if (darkMode) Color.DarkGray else Color.White
                            )
                            .padding(25.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Text(
                            text = "Animated Card",
                            fontSize = 24.sp,
                            color = textColor
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = "Material Theming with Compose Animation",
                            color = textColor
                        )

                        Spacer(modifier = Modifier.height(cardElevation))
                    }
                }
            }
        }
    }
}