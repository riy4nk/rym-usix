package app.riynk.rymusix.innertube.pages

import app.riynk.rymusix.innertube.models.SongItem

data class PlaylistContinuationPage(
    val songs: List<SongItem>,
    val continuation: String?,
)
