/**
 * rymusix Project (C) 2026
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See NOTICE for contributors
 */

package app.riynk.rymusix.models

import app.riynk.rymusix.innertube.models.YTItem
import app.riynk.rymusix.db.entities.LocalItem

data class SimilarRecommendation(
    val title: LocalItem,
    val items: List<YTItem>,
)
