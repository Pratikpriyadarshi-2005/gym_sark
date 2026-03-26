package com.example.gymsark

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gymsark.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    displayName: String?,
    onLogout: () -> Unit,
    onNavigateToSettings: () -> Unit,
    onNavigateToProfile: () -> Unit
) {
    var menuExpanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { /* Title removed */ },
                navigationIcon = {
                    IconButton(onClick = onNavigateToProfile) {
                        Icon(Icons.Default.AccountCircle, contentDescription = "Profile")
                    }
                },
                actions = {
                    Box {
                        IconButton(onClick = { menuExpanded = true }) {
                            Icon(Icons.Default.MoreVert, contentDescription = "Settings menu")
                        }
                        DropdownMenu(
                            expanded = menuExpanded,
                            onDismissRequest = { menuExpanded = false }
                        ) {
                            DropdownMenuItem(
                                text = { Text("Settings") },
                                onClick = { onNavigateToSettings(); menuExpanded = false },
                                leadingIcon = { Icon(Icons.Default.Settings, contentDescription = null) }
                            )
                            DropdownMenuItem(
                                text = { Text("Logout") },
                                onClick = { onLogout(); menuExpanded = false },
                                leadingIcon = { Icon(Icons.Default.ExitToApp, contentDescription = null) }
                            )
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            Column(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(16.dp)
            ) {
                if (displayName != null) {
                    Text("Welcome, $displayName!", style = MaterialTheme.typography.headlineMedium)
                    Text("to Gym Shark Family", style = MaterialTheme.typography.bodyLarge)
                } else {
                    Text("Welcome to Gym Shark!", style = MaterialTheme.typography.headlineMedium)
                }
            }

            // --- Animated Card with Text Shadow ---
            val infiniteTransition = rememberInfiniteTransition(label = "pulse-animation")
            val scale by infiniteTransition.animateFloat(
                initialValue = 1f,
                targetValue = 1.05f, // Increased the zoom effect
                animationSpec = infiniteRepeatable(
                    animation = tween(1200, easing = FastOutSlowInEasing),
                    repeatMode = RepeatMode.Reverse
                ),
                label = "scale"
            )

            Card(
                modifier = Modifier
                    .align(Alignment.Center)
                    .scale(scale) // Animate the size of the entire card
                    .padding(horizontal = 32.dp)
                    .clickable { /* TODO: Add navigation to gym map */ },
                shape = MaterialTheme.shapes.large,
                elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
            ) {
                Box(contentAlignment = Alignment.BottomCenter) {
                    Image(
                        painter = painterResource(id = R.drawable.wheregym),
                        contentDescription = "Find a gym map background",
                        contentScale = ContentScale.Crop, // Crop to fill the card bounds
                        modifier = Modifier.fillMaxWidth()
                    )
                    // Added a text shadow for better visibility
                    val textShadow = Shadow(color = Color.Black.copy(alpha = 0.8f), offset = Offset(4f, 4f), blurRadius = 8f)
                    Text(
                        text = "where is my gym",
                        style = MaterialTheme.typography.headlineSmall.copy(shadow = textShadow),
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}
