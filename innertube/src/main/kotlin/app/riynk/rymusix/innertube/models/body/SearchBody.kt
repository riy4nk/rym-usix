package app.riynk.rymusix.innertube.models.body

import app.riynk.rymusix.innertube.models.Context
import kotlinx.serialization.Serializable

@Serializable
data class SearchBody(
    val context: Context,
    val query: String?,
    val params: String?,
)
