package app.riynk.rymusix.innertube.models.body

import app.riynk.rymusix.innertube.models.Context
import kotlinx.serialization.Serializable

@Serializable
data class GetSearchSuggestionsBody(
    val context: Context,
    val input: String,
)
