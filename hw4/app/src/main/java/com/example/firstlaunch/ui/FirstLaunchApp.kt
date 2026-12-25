package com.example.firstlaunch.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.firstlaunch.domain.SortMode
import com.example.firstlaunch.ui.main.MainScreen
import com.example.firstlaunch.ui.navigation.Routes
import com.example.firstlaunch.ui.onboarding.OnboardingScreen
import com.example.firstlaunch.ui.onboarding.onboardingPages

@Composable
fun FirstLaunchApp(
    startDestination: String,
    savedSortMode: SortMode,
    onOnboardingCompleted: () -> Unit,
    onSortModeSelected: (SortMode) -> Unit,
    modifier: Modifier = Modifier,
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier,
    ) {
        composable(
            route = Routes.ONBOARDING_PATTERN,
            arguments = listOf(
                navArgument(Routes.ARG_INITIAL_PAGE) {
                    type = NavType.IntType
                    defaultValue = 0
                },
            ),
        ) { backStackEntry ->
            val initialPage = backStackEntry.arguments
                ?.getInt(Routes.ARG_INITIAL_PAGE)
                ?.coerceIn(onboardingPages.indices)
                ?: 0

            OnboardingScreen(
                initialPage = initialPage,
                onFinished = {
                    onOnboardingCompleted()
                    navController.navigate(Routes.main(savedSortMode)) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            inclusive = true
                        }
                        launchSingleTop = true
                    }
                },
            )
        }

        composable(
            route = Routes.MAIN_PATTERN,
            arguments = listOf(
                navArgument(Routes.ARG_SORT_MODE) {
                    type = NavType.StringType
                    defaultValue = SortMode.DEFAULT.name
                },
            ),
        ) { backStackEntry ->
            val sortModeArgument = backStackEntry.arguments
                ?.getString(Routes.ARG_SORT_MODE)

            MainScreen(
                initialSortMode = SortMode.fromName(sortModeArgument),
                onSortModeSelected = onSortModeSelected,
            )
        }
    }
}
