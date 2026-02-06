package com.example.superheros.components

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.superheros.model.Hero
import androidx.compose.foundation.lazy.items


@Composable
fun HeroApp(modifier: Modifier = Modifier, hero: List<Hero>) {
    Scaffold(
     topBar = {
         TopBar()
     }
    ) { it ->
        LazyColumn(contentPadding = it) {
            items(hero){
                HeroCard(it)
            }
        }
    }
}