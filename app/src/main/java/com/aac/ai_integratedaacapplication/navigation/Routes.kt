package com.aac.ai_integratedaacapplication.navigation

/**
 * Navigation routes for the AAC app. Every screen has a single route.
 */
sealed class Route(val path: String) {
    data object Loading : Route("loading")
    data object Welcome : Route("welcome")
    data object LanguageSelection : Route("language")
    data object Registration : Route("registration")
    data object Home : Route("home")
    data object TalkNow : Route("talk_now")
    data object Dashboard : Route("dashboard")
    data object Settings : Route("settings")
}
