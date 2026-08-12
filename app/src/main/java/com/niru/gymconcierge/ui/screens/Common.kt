package com.niru.gymconcierge.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.niru.gymconcierge.ui.theme.Mark

/** Monospace eyebrow label used for all data captions. */
@Composable
fun Eyebrow(text: String, modifier: Modifier = Modifier, color: Color = MaterialTheme.colorScheme.onSurfaceVariant) {
    Text(text.uppercase(), style = MaterialTheme.typography.labelSmall, color = color, modifier = modifier)
}

@Composable
fun Chip(text: String, modifier: Modifier = Modifier, color: Color = Mark) {
    Box(
        modifier
            .border(1.dp, color, RoundedCornerShape(2.dp))
            .padding(horizontal = 6.dp, vertical = 2.dp)
    ) { Eyebrow(text, color = color) }
}

@Composable
fun SolidChip(text: String, modifier: Modifier = Modifier) {
    Box(
        modifier
            .background(Mark, RoundedCornerShape(2.dp))
            .padding(horizontal = 6.dp, vertical = 3.dp)
    ) { Eyebrow(text, color = Color.White) }
}
