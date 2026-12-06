package com.example.studyplanner.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val StudyPlannerColors = lightColorScheme(
    primary = Navy,
    secondary = Teal,
    background = PaleBlue,
    surface = PaleBlue
)

@Composable
fun StudyPlannerTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = StudyPlannerColors,
        typography = androidx.compose.material3.Typography(),
        content = content
    )
}
