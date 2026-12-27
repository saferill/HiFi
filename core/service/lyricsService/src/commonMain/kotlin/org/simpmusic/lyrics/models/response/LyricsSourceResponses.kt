package org.HiFi.lyrics.models.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class LrcRedSearchResponse(
    val results: List<LrcRedResult> = emptyList(),
)

@Serializable
internal data class LrcRedResult(
    val id: String? = null,
    @SerialName("track_name") val trackName: String? = null,
    @SerialName("artist_name") val artistName: String? = null,
    val duration: Double? = null,
    val lyricsUrl: String? = null,
    @SerialName("timing_type") val timingType: String? = null,
)

@Serializable
internal data class NetEaseSearchResponse(
    val result: Result? = null,
) {
    @Serializable
    data class Result(
        val songs: List<NetEaseSong> = emptyList(),
    )
}

@Serializable
internal data class NetEaseSong(
    val id: Long = 0,
    val name: String = "",
    @SerialName("ar") val artists: List<Artist> = emptyList(),
    @SerialName("dt") val durationMs: Long = 0,
) {
    @Serializable
    data class Artist(
        val name: String? = null,
    )
}

@Serializable
internal data class NetEaseLyricsResponse(
    val lrc: Text? = null,
) {
    @Serializable
    data class Text(
        val lyric: String? = null,
    )
}
