/**
 * rymusix Project (C) 2026
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See NOTICE for contributors
 */

package app.riynk.rymusix.ui.screens.library

import androidx.compose.runtime.Composable
import app.riynk.rymusix.LocalNavController

@Composable
fun LibraryScreen() {
    val navController = LocalNavController.current
    RymusixLibraryHome(navController)
}
