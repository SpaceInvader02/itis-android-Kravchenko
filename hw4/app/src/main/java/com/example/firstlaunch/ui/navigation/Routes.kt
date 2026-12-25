package com.example.firstlaunch.ui.navigation

import com.example.firstlaunch.domain.SortMode

object Routes {
    const val ARG_INITIAL_PAGE = "initialPage"
    const val ARG_SORT_MODE = "sortMode"

    const val ONBOARDING_PATTERN = "onboarding/{$ARG_INITIAL_PAGE}"
    const val MAIN_PATTERN = "main/{$ARG_SORT_MODE}"

    fun onboarding(initialPage: Int = 0): String = "onboarding/$initialPage"

    fun main(sortMode: SortMode): String = "main/${sortMode.name}"
}
