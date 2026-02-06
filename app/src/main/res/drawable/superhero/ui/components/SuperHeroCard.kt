package com.example.superhero.ui.components


import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.superhero.model.Hero

@Composable
fun SuperHeroCard(modifier: Modifier = Modifier,hero: Hero ) {
    Card(
        elevation = CardDefaults.cardElevation(2.dp),
        modifier = modifier


    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth().
                padding(16.dp)
                .size(72.dp)
        ) {
            SuperHeroInfo(hero.nameRes, hero.descriptionRes)
            Spacer(Modifier.width(16.dp))
            SuperHeroIcon( hero.imageRes, hero.descriptionRes )
        }
    }
}