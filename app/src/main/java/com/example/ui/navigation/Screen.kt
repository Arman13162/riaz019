package com.example.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.ContactPage
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.SportsEsports
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Work
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.filled.Verified
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(
    val route: String,
    val title: String,
    val icon: ImageVector
) {

    object Home : Screen(
        "home",
        "Home",
        Icons.Default.Home
    )

    object About : Screen(
        "about",
        "About Me",
        Icons.Default.Person
    )

    object Skills : Screen(
        "skills",
        "Skills",
        Icons.Default.AutoAwesome
    )

    object AiSection : Screen(
        "ai_section",
        "ArmanAI",
        Icons.Default.Psychology
    )

    object Projects : Screen(
        "projects",
        "Projects",
        Icons.Default.Work
    )

    object Gaming : Screen(
        "gaming",
        "Gaming",
        Icons.Default.SportsEsports
    )

    object Favorites : Screen(
        "favorites",
        "Favorites",
        Icons.Default.Star
    )

    object Gallery : Screen(
        "gallery",
        "Gallery",
        Icons.Default.Category
    )

    object Experience : Screen(
        "experience",
        "Experience",
        Icons.Default.Work
    )

    object Certificates : Screen(
        "certificates",
        "Certificates",
        Icons.Default.Verified
    )

    object Countries : Screen(
        "countries",
        "Countries",
        Icons.Default.Public
    )

    object Companies : Screen(
        "companies",
        "Companies",
        Icons.Default.Category
    )

    object Contact : Screen(
        "contact",
        "Contact",
        Icons.Default.ContactPage
    )

    object AppSettings : Screen(
        "settings",
        "Settings",
        Icons.Default.Settings
    )


    companion object {

        // Bottom Navigation
        val bottomNavItems get() = listOf(
            Home,
            About,
            AiSection,
            Projects,
            Contact
        )


        // All App Screens
        val allScreens get() = listOf(
            Home,
            About,
            Skills,
            AiSection,
            Projects,
            Gaming,
            Favorites,
            Gallery,
            Experience,
            Certificates,
            Countries,
            Companies,
            Contact,
            AppSettings
        )
    }
}