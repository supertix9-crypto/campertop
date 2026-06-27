package com.example.campertop

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable data object Main : NavKey
@Serializable data object Maintenance : NavKey
@Serializable data object Checklist : NavKey
@Serializable data object PackingList : NavKey
@Serializable data object Notifications : NavKey
