package com.example.firstlaunch.data

import android.content.Context
import androidx.core.content.edit
import com.example.firstlaunch.domain.SortMode

class AppPreferences(context: Context) {

    private val preferences =
        context.applicationContext.getSharedPreferences(PREFERENCES_NAME, Context.MODE_PRIVATE)

    fun isOnboardingCompleted(): Boolean =
        preferences.getBoolean(KEY_ONBOARDING_COMPLETED, false)

    fun getSortMode(): SortMode =
        SortMode.fromName(preferences.getString(KEY_SORT_MODE, null))

    fun completeOnboarding() {
        preferences.edit(commit = true) {
            putBoolean(KEY_ONBOARDING_COMPLETED, true)
        }
    }

    fun setSortMode(mode: SortMode) {
        preferences.edit(commit = true) {
            putString(KEY_SORT_MODE, mode.name)
        }
    }

    private companion object {
        const val PREFERENCES_NAME = "first_launch_preferences"
        const val KEY_ONBOARDING_COMPLETED = "onboarding_completed"
        const val KEY_SORT_MODE = "sort_mode"
    }
}
