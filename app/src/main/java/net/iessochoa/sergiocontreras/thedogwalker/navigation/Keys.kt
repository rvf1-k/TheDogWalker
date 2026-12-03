package net.iessochoa.sergiocontreras.thedogwalker.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object DogListScreen: NavKey

@Serializable
data class DogDetailScreen(val id: Int): NavKey
