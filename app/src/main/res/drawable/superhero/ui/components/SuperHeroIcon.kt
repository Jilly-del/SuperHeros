package com.example.superhero.ui.components

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.autofill.ContentType
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

@Composable
fun SuperHeroIcon(
    @DrawableRes superIcon: Int,
    @StringRes superDes: Int
    ) {
    Image(
        painter = painterResource(id = superIcon),
        contentDescription = stringResource(superDes),
        modifier = Modifier
            .size(72.dp)
            .clip(MaterialTheme.shapes.small),
    )
}