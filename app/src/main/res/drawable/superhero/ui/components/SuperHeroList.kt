package com.example.superhero.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun SuperHoreList(modifier: Modifier = Modifier) {
    LazyColumn() {
        items(HeroesRepository.heroes){
            SuperHeroCard(
                modifier = modifier.padding(16.dp),
                it
            )
        }
    }

}