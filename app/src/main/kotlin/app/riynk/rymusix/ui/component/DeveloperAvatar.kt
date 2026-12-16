/*
 * rymusix Project (C) 2026
 * Licensed under GPL-3.0 | See NOTICE for contributors
 */

package app.riynk.rymusix.ui.component

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import app.riynk.rymusix.R

private const val DEVELOPER_AVATAR_URL = "https://unavatar.io/instagram/riynkk_"

/** Shared RYMUSIX developer portrait used by every developer-profile surface. */
@Composable
fun DeveloperAvatar(
    size: Dp,
    modifier: Modifier = Modifier,
) {
    val fallback = painterResource(R.drawable.person)
    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(DEVELOPER_AVATAR_URL)
            .crossfade(true)
            .build(),
        contentDescription = "Foto profil developer RYMUSIX",
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(size)
            .clip(CircleShape),
        placeholder = fallback,
        error = fallback,
    )
}
