package com.example.retrogolf

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.retrogolf.firebase.FirebaseManager

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        FirebaseManager.initialize(this)
        
        setContent {
            RetroGolfTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    var user by remember { mutableStateOf(FirebaseManager.auth.currentUser) }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1A1C2C)),
        contentAlignment = Alignment.Center
    ) {
        if (user == null) {
            LoginScreen {
                user = FirebaseManager.auth.currentUser
            }
        } else {
            var screen by remember { mutableStateOf("lobby") }
            
            when (screen) {
                "lobby" -> LobbyScreen(
                    email = user?.email ?: "Player",
                    onLogout = {
                        FirebaseManager.auth.signOut()
                        user = null
                    },
                    onStartGame = { screen = "game" }
                )
                "game" -> GameScreen(
                    onExit = { screen = "lobby" }
                )
            }
        }
    }
}

@Composable
fun LoginScreen(onLogin: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.padding(32.dp)
    ) {
        Text(
            text = "RETRO GOLF 3x3",
            color = Color(0xFFFFCD75),
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
            lineHeight = 40.sp
        )
        
        Spacer(modifier = Modifier.height(8.dp))
        
        Text(
            text = "ANDROID EDITION",
            color = Color(0xFF847E87),
            fontSize = 12.sp,
            letterSpacing = 4.sp
        )
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Button(
            onClick = {
                // Anonymous sign in for quick demo
                FirebaseManager.auth.signInAnonymously().addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        onLogin()
                    }
                }
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38D973)),
            shape = MaterialTheme.shapes.extraSmall
        ) {
            Text(
                text = "START GAME",
                color = Color(0xFF1A1C2C),
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
        }
    }
}

@Composable
fun LobbyScreen(email: String, onLogout: () -> Unit, onStartGame: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.padding(32.dp)
    ) {
        Text(
            text = "WELCOME, $email",
            color = Color(0xFFFFCD75),
            fontSize = 18.sp,
            textAlign = TextAlign.Center
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Button(
            onClick = onStartGame,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF38D973)),
            shape = MaterialTheme.shapes.extraSmall
        ) {
            Text(text = "START NEW GAME", color = Color(0xFF1A1C2C))
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        Button(
            onClick = { /* Navigate to Join */ },
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF29366F)),
            shape = MaterialTheme.shapes.extraSmall
        ) {
            Text(text = "JOIN ROOM", color = Color.White)
        }
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Button(
            onClick = onLogout,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB13E53)),
            shape = MaterialTheme.shapes.extraSmall
        ) {
            Text(text = "LOGOUT", color = Color.White)
        }
    }
}

@Composable
fun GameScreen(onExit: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "GAME BOARD",
            color = Color(0xFFFFCD75),
            fontSize = 24.sp
        )
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Box(
            modifier = Modifier
                .height(200.dp)
                .background(Color(0xFF29366F))
                .padding(32.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "RETRO GRID 3x3\n(COMING SOON)",
                color = Color.White,
                textAlign = TextAlign.Center
            )
        }
        
        Spacer(modifier = Modifier.height(64.dp))
        
        Button(
            onClick = onExit,
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFB13E53)),
            shape = MaterialTheme.shapes.extraSmall
        ) {
            Text("EXIT TO LOBBY")
        }
    }
}

@Composable
fun RetroGolfTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        content = content
    )
}
