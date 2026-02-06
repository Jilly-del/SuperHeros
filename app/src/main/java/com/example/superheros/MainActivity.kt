package com.example.superheros

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.superheros.components.HeroApp
import com.example.superheros.components.HeroesRepository
import com.example.superheros.ui.theme.SuperheroesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SuperheroesTheme() {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HeroApp(modifier = Modifier, HeroesRepository.heroes)
                }
            }
        }
    }
}
