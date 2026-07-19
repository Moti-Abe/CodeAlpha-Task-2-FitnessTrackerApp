package com.example.digitaltrainer.ui

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.digitaltrainer.domain.model.ThemeMode
import com.example.digitaltrainer.ui.navigation.AppNavHost
import com.example.digitaltrainer.ui.settings.AppSettingsViewModel
import com.example.digitaltrainer.ui.theme.DigitalTrainerTheme

@Composable
fun DigitalTrainerApp(
    viewModel: AppSettingsViewModel = hiltViewModel()
) {
    val themeMode by viewModel.themeMode.collectAsState()
    val darkTheme = when (themeMode) {
        ThemeMode.Light -> false
        ThemeMode.Dark -> true
        ThemeMode.System -> isSystemInDarkTheme()
    }

    DigitalTrainerTheme(darkTheme = darkTheme) {
        AppNavHost()
    }
}

