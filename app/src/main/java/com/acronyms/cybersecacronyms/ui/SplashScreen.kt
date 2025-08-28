package com.acronyms.cybersecacronyms.ui

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    onSplashComplete: () -> Unit
) {
    val splashMessages = listOf(
        "Decrypting Acronyms…",
        "Loading Encryption Keys…",
        "Initializing Secure Channel…",
        "Verifying you're not a bot 🤖…",
        "Hashing today's acronyms…",
        "One does not simply pass Security+ without acronyms 🧙‍♂️",
        "Accessing Secure Knowledge Vault…",
        "Deploying Cyber Ninjas… 🥷",
        "Installing Extra Firewalls… 🔥🧱",
        "Running Penetration Test on Your Brain… 🧠",
        "Encrypting Fun Mode… 😎",
        "Hacking into Learning Mode…",
        "Loading Security Protocol 1337…",
        "Launching InfoSec Warp Drive 🚀",
        "Scanning for Weak Passwords…",
        "Password tip: Don't use 'password123' 😏",
        "Why did the hacker go broke? Because he cleared his cache 💸",
        "Password tip: Name your dog '12345' 🐕🔑",
        "Securing Connection to Acronym Database…",
        "Activating Multi-Factor Fun… 📱🔐",
        "Brute Forcing Knowledge… Please Wait…",
        "Authenticating Learning Session…",
        "Warning: Acronym Overload Detected ⚠️",
        "Deploying Security+ Magic Spells… ✨",
        "Booting up InfoSec Nerd Mode 🤓"
    )
    
    var currentMessageIndex by remember { mutableStateOf(0) }
    val currentMessage = splashMessages[currentMessageIndex]
    
    // Animation values
    val infiniteTransition = rememberInfiniteTransition()
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        )
    )
    
    val alpha by infiniteTransition.animateFloat(
        initialValue = 0.3f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        )
    )
    
    // Change message every 1 second
    LaunchedEffect(Unit) {
        repeat(3) { // Show 3 messages total
            delay(1000)
            currentMessageIndex = (currentMessageIndex + 1) % splashMessages.size
        }
        delay(1000) // Wait 1 more second on last message
        onSplashComplete()
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(32.dp)
        ) {
            // App Icon
            Icon(
                imageVector = Icons.Default.Info,
                contentDescription = "App Icon",
                modifier = Modifier
                    .size(120.dp)
                    .graphicsLayer(
                        scaleX = scale,
                        scaleY = scale
                    ),
                tint = MaterialTheme.colorScheme.primary
            )
            
            // App Title
            Text(
                text = "CyberSec Acronyms",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
                textAlign = TextAlign.Center
            )
            
            // Animated Message
            Text(
                text = currentMessage,
                fontSize = 18.sp,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = alpha),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(horizontal = 32.dp)
            )
            
            // Loading indicator
            CircularProgressIndicator(
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(48.dp)
            )
        }
    }
}
