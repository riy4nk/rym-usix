package app.riynk.rymusix.innertube.pages

import app.riynk.rymusix.innertube.models.Album
import app.riynk.rymusix.innertube.models.AlbumItem
import app.riynk.rymusix.innertube.models.Artist
import app.riynk.rymusix.innertube.models.ArtistItem
import app.riynk.rymusix.innertube.models.MusicResponsiveListItemRenderer
import app.riynk.rymusix.innertube.models.MusicTwoRowItemRenderer
import app.riynk.rymusix.innertube.models.PlaylistItem
import app.riynk.rymusix.innertube.models.SongItem
import app.riynk.rymusix.innertube.models.YTItem
import app.riynk.rymusix.innertube.models.oddElements
import app.riynk.rymusix.innertube.utils.parseTime

data class LibraryAlbumsPage(
    val albums: List<AlbumItem>,
    val continuation: String?,
) {
    companion object {
        fun fromMusicTwoRowItemRenderer(renderer: MusicTwoRowItemRenderer): AlbumItem? {
            return AlbumItem(
                        browseId = renderer.navigationEndpoint.browseEndpoint?.browseId ?: return null,
                        playlistId = renderer.thumbnailOverlay?.musicItemThumbnailOverlayRenderer?.content
                            ?.musicPlayButtonRenderer?.playNavigationEndpoint
                            ?.watchPlaylistEndpoint?.playlistId ?: return null,
                        title = renderer.title.runs?.firstOrNull()?.text ?: return null,
                        artists = null,
                        year = renderer.subtitle?.runs?.lastOrNull()?.text?.toIntOrNull(),
                        thumbnail = renderer.thumbnailRenderer.musicThumbnailRenderer?.getThumbnailUrl() ?: return null,
                        explicit = renderer.subtitleBadges?.find {
                            it.musicInlineBadgeRenderer?.icon?.iconType == "MUSIC_EXPLICIT_BADGE"
                        } != null
                    )
        }
    }
}
