package app.riynk.rymusix.innertube.pages

import app.riynk.rymusix.innertube.models.YTItem

data class ArtistItemsContinuationPage(
    val items: List<YTItem>,
    val continuation: String?,
)
