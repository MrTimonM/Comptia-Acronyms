package com.acronyms.cybersecacronyms

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.acronyms.cybersecacronyms.data.AcronymRepository
import com.acronyms.cybersecacronyms.data.UserPreferences
import com.acronyms.cybersecacronyms.ui.MainNavigation
import com.acronyms.cybersecacronyms.ui.MainViewModel
import com.acronyms.cybersecacronyms.ui.MainViewModelFactory
import com.acronyms.cybersecacronyms.ui.SplashScreen
import com.acronyms.cybersecacronyms.ui.theme.CyberSecAcronymsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CyberSecAcronymsApp()
        }
    }
}

@Composable
fun CyberSecAcronymsApp() {
    val viewModel: MainViewModel = viewModel(
        factory = MainViewModelFactory(
            AcronymRepository(LocalContext.current),
            UserPreferences(LocalContext.current)
        )
    )
    
    val selectedTheme = viewModel.selectedTheme.collectAsState(initial = "dracula").value
    var showSplash = remember { mutableStateOf(true) }
    
    CyberSecAcronymsTheme(selectedTheme = selectedTheme) {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            if (showSplash.value) {
                SplashScreen(
                    onSplashComplete = { showSplash.value = false }
                )
            } else {
                MainNavigation(viewModel = viewModel)
            }
        }
    }
}