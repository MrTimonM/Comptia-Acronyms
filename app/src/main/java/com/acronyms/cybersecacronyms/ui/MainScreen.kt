package com.acronyms.cybersecacronyms.ui

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.animation.core.*
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.navigationBarsPadding
import com.acronyms.cybersecacronyms.data.Acronym

@Composable
fun MainScreen(
    viewModel: MainViewModel,
    onSettingsClick: () -> Unit,
    onQuizClick: () -> Unit,
    onSearchClick: () -> Unit,
    onFavoritesClick: () -> Unit
) {
    val currentAcronym by viewModel.currentAcronymIndex.collectAsState()
    val acronyms by viewModel.acronyms.collectAsState()
    val showDefinition by viewModel.showDefinition.collectAsState()
    val showScenario by viewModel.showScenario.collectAsState()
    
    Log.d("MainScreen", "Current acronym index: $currentAcronym, Total acronyms: ${acronyms.size}")
    
    val currentAcronymData = if (acronyms.isNotEmpty() && currentAcronym < acronyms.size) {
        acronyms[currentAcronym]
    } else null
    
    Log.d("MainScreen", "Current acronym data: ${currentAcronymData?.shortForm ?: "null"}")
    
    AcronymDisplayScreen(
        acronym = currentAcronymData,
        showDefinition = showDefinition,
        showScenario = showScenario,
        onFavoriteToggle = { currentAcronymData?.let { viewModel.toggleFavorite(it) } },
        onNext = { viewModel.nextAcronym() },
        onPrevious = { viewModel.previousAcronym() },
        onSettingsClick = onSettingsClick,
        onQuizClick = onQuizClick,
        onSearchClick = onSearchClick,
        onFavoritesClick = onFavoritesClick
    )
}

@Composable
fun AcronymDisplayScreen(
    acronym: Acronym?,
    showDefinition: Boolean,
    showScenario: Boolean,
    onFavoriteToggle: () -> Unit,
    onNext: () -> Unit,
    onPrevious: () -> Unit,
    onSettingsClick: () -> Unit,
    onQuizClick: () -> Unit,
    onSearchClick: () -> Unit,
    onFavoritesClick: () -> Unit
) {
    var dragOffset by remember { mutableStateOf(0f) }
    var isDragging by remember { mutableStateOf(false) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Top Bar
        TopBar(
            onSearchClick = onSearchClick,
            onSettingsClick = onSettingsClick
        )
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Main Content Area
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .pointerInput(Unit) {
                    detectDragGestures(
                        onDragStart = { isDragging = true },
                        onDragEnd = { 
                            isDragging = false
                            if (dragOffset > 200f) {
                                onNext()
                            } else if (dragOffset < -200f) {
                                onPrevious()
                            }
                            dragOffset = 0f
                        },
                        onDrag = { change, _ ->
                            change.consume()
                            dragOffset += change.position.y
                        }
                    )
                }
        ) {
            if (acronym != null) {
                AcronymCard(
                    acronym = acronym,
                    showDefinition = showDefinition,
                    showScenario = showScenario,
                    onFavoriteToggle = onFavoriteToggle,
                    modifier = Modifier.graphicsLayer(
                        translationY = if (isDragging) dragOffset * 0.3f else 0f,
                        alpha = if (isDragging) 0.8f else 1f
                    )
                )
            } else {
                LoadingIndicator()
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Bottom Navigation
        BottomNavigation(
            onQuizClick = onQuizClick,
            onSettingsClick = onSettingsClick,
            onFavoritesClick = onFavoritesClick
        )
    }
}

@Composable
fun TopBar(
    onSearchClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Progress indicator (placeholder for now)
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            CircularProgressIndicator(
                progress = 0.3f,
                modifier = Modifier.size(24.dp),
                color = MaterialTheme.colorScheme.primary,
                strokeWidth = 3.dp
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Progress",
                color = MaterialTheme.colorScheme.onBackground,
                fontSize = 16.sp
            )
        }
        
        // Search button
        IconButton(onClick = onSearchClick) {
            Icon(
                imageVector = Icons.Default.Search,
                contentDescription = "Search",
                tint = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
fun AcronymCard(
    acronym: Acronym,
    showDefinition: Boolean,
    showScenario: Boolean,
    onFavoriteToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        Column(
            modifier = Modifier.padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Acronym
            Text(
                text = acronym.shortForm,
                fontSize = 48.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center
            )
            
            // Divider
            Divider(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                color = MaterialTheme.colorScheme.primary,
                thickness = 2.dp
            )
            
            // Full Form
            Text(
                text = acronym.fullForm,
                fontSize = 20.sp,
                color = MaterialTheme.colorScheme.onSurface,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            // Definition (if enabled)
            if (showDefinition) {
                Text(
                    text = acronym.definition,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
            
            // Scenario (if enabled)
            if (showScenario) {
                Text(
                    text = acronym.scenario,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }
            
            // Action Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                // Share button
                IconButton(onClick = { /* TODO: Implement share */ }) {
                    Icon(
                        imageVector = Icons.Default.Share,
                        contentDescription = "Share",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
                
                // Sound button
                IconButton(onClick = { /* TODO: Implement text-to-speech */ }) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Text to Speech",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
                
                // Favorite button
                IconButton(onClick = onFavoriteToggle) {
                    Icon(
                        imageVector = if (acronym.isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                        contentDescription = "Toggle Favorite",
                        tint = if (acronym.isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}

@Composable
fun BottomNavigation(
    onQuizClick: () -> Unit,
    onSettingsClick: () -> Unit,
    onFavoritesClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Favorites button
            IconButton(onClick = onFavoritesClick) {
                Icon(
                    imageVector = Icons.Default.Favorite,
                    contentDescription = "Favorites",
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
            
            // Quiz button
            IconButton(onClick = onQuizClick) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = "Quiz",
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
            
            // Settings button
            IconButton(onClick = onSettingsClick) {
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Settings",
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

@Composable
fun LoadingIndicator() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator(
            color = MaterialTheme.colorScheme.primary
        )
    }
}
