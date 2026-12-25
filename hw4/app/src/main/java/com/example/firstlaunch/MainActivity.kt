package com.example.firstlaunch

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.firstlaunch.data.AppPreferences
import com.example.firstlaunch.ui.FirstLaunchApp
import com.example.firstlaunch.ui.navigation.Routes
import com.example.firstlaunch.ui.theme.FirstLaunchTheme

class MainActivity : ComponentActivity() {

    private val preferences: AppPreferences by lazy {
        AppPreferences(applicationContext)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(
                Color.TRANSPARENT,
                Color.argb(0x80, 0x1B, 0x1B, 0x1B),
            ),
        )

        val savedSortMode = preferences.getSortMode()
        val startDestination = if (preferences.isOnboardingCompleted()) {
            Routes.main(savedSortMode)
        } else {
            Routes.onboarding(initialPage = 0)
        }

        setContent {
            FirstLaunchTheme {
                FirstLaunchApp(
                    startDestination = startDestination,
                    savedSortMode = savedSortMode,
                    onOnboardingCompleted = preferences::completeOnboarding,
                    onSortModeSelected = preferences::setSortMode,
                )
            }
        }
    }
}
