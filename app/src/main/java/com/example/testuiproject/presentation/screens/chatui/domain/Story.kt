package com.example.testuiproject.presentation.screens.chatui.domain

import androidx.annotation.DrawableRes
import com.example.testuiproject.R

data class Story(
    val id: Int,
    val name: String,
    @DrawableRes val icon: Int
)

val stroyData = listOf(
    Story(
        1, "Riki", R.drawable.ic_launcher_background
    ),
    Story(
        2, "Aiki", R.drawable.ic_launcher_background
    ),
    Story(
        3, "Biki", R.drawable.ic_launcher_background
    ),
    Story(
        4, "Ciki", R.drawable.ic_launcher_background
    ),
    Story(
        5, "Diki", R.drawable.ic_launcher_background
    ),
    Story(
        6, "Miki", R.drawable.ic_launcher_background
    ),
    Story(
        7, "Eiki", R.drawable.ic_launcher_background
    ),
)
