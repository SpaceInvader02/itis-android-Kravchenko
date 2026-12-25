package com.example.firstlaunch.ui.onboarding

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.firstlaunch.R

data class OnboardingPage(
    @DrawableRes val imageRes: Int,
    @StringRes val titleRes: Int,
    @StringRes val descriptionRes: Int,
    @StringRes val imageDescriptionRes: Int,
)

val onboardingPages: List<OnboardingPage> = listOf(
    OnboardingPage(
        imageRes = R.drawable.onboarding_1,
        titleRes = R.string.onboarding_title_1,
        descriptionRes = R.string.onboarding_description_1,
        imageDescriptionRes = R.string.onboarding_image_description_1,
    ),
    OnboardingPage(
        imageRes = R.drawable.onboarding_2,
        titleRes = R.string.onboarding_title_2,
        descriptionRes = R.string.onboarding_description_2,
        imageDescriptionRes = R.string.onboarding_image_description_2,
    ),
    OnboardingPage(
        imageRes = R.drawable.onboarding_3,
        titleRes = R.string.onboarding_title_3,
        descriptionRes = R.string.onboarding_description_3,
        imageDescriptionRes = R.string.onboarding_image_description_3,
    ),
    OnboardingPage(
        imageRes = R.drawable.onboarding_4,
        titleRes = R.string.onboarding_title_4,
        descriptionRes = R.string.onboarding_description_4,
        imageDescriptionRes = R.string.onboarding_image_description_4,
    ),
    OnboardingPage(
        imageRes = R.drawable.onboarding_5,
        titleRes = R.string.onboarding_title_5,
        descriptionRes = R.string.onboarding_description_5,
        imageDescriptionRes = R.string.onboarding_image_description_5,
    ),
)
