package com.acronyms.cybersecacronyms.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    viewModel: MainViewModel,
    onBackClick: () -> Unit
) {
    val currentQuizAcronym by viewModel.quizQuestion.collectAsState()
    val showQuizAnswer by viewModel.showQuizAnswer.collectAsState()
    val quizTimer by viewModel.quizTimer.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.startQuiz()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Quiz Mode") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            if (currentQuizAcronym != null) {
                // Timer
                if (!showQuizAnswer) {
                    Text(
                        text = "Timer: ${quizTimer}s",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                // Quiz Card
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(32.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        if (!showQuizAnswer) {
                            // Question Mode
                            Text(
                                text = "What does this acronym mean?",
                                fontSize = 18.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(bottom = 24.dp)
                            )
                            
                            Text(
                                text = currentQuizAcronym!!.shortForm,
                                fontSize = 48.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center
                            )
                        } else {
                            // Answer Mode
                            Text(
                                text = currentQuizAcronym!!.shortForm,
                                fontSize = 36.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(bottom = 16.dp)
                            )
                            
                            Divider(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 16.dp),
                                color = MaterialTheme.colorScheme.primary,
                                thickness = 2.dp
                            )
                            
                            Text(
                                text = currentQuizAcronym!!.fullForm,
                                fontSize = 20.sp,
                                color = MaterialTheme.colorScheme.onSurface,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(bottom = 16.dp)
                            )
                            
                            Text(
                                text = currentQuizAcronym!!.definition,
                                fontSize = 16.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f),
                                textAlign = TextAlign.Center
                            )
                        }
                    }
                }

                // Action Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    if (showQuizAnswer) {
                        // Next Question Button
                        Button(
                            onClick = { viewModel.nextQuizQuestion() },
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Icon(Icons.Default.ArrowForward, contentDescription = "Next")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Next Question")
                        }
                    } else {
                        // Stop Quiz Button
                        OutlinedButton(
                            onClick = onBackClick,
                            modifier = Modifier.padding(8.dp)
                        ) {
                            Icon(Icons.Default.Close, contentDescription = "Stop")
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Stop Quiz")
                        }
                    }
                }
            } else {
                // Loading state
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
        }
    }
}
