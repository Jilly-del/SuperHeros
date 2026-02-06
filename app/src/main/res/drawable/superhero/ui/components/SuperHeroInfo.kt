package com.example.superhero.ui.components

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

@Composable
fun SuperHeroInfo(
    @StringRes heroDesc:  Int,
    @StringRes heroTitle: Int,
) {
    Column(
    ) {
        Text(
            text = stringResource(heroDesc),
            style = MaterialTheme.typography.displaySmall
        )
        Text(
            text = stringResource(heroTitle),
            style = MaterialTheme.typography.bodyLarge
        )
    }

}