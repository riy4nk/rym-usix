package app.riynk.rymusix.innertube.pages

import app.riynk.rymusix.innertube.models.YTItem

data class LibraryContinuationPage(
    val items: List<YTItem>,
    val continuation: String?,
)
