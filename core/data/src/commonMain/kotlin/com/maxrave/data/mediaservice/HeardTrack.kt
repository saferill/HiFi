package com.maxrave.data.mediaservice

import com.maxrave.domain.data.player.PlayerConstants
import com.maxrave.domain.mediaservice.player.MediaPlayerInterface
import kotlin.concurrent.Volatile

/**
 * Tells whether a track change ends a real listen, so Analytics does not count a song nobody
 * heard (e.g. a queue restored at startup or a paused seek).
 */
internal class HeardTrack(
    private val player: MediaPlayerInterface,
) {
    @Volatile
    private var heard = false

    fun onTick() {
        if (player.isPlaying) heard = true
    }

    fun onTransition(
        fromMediaId: String,
        toMediaId: String?,
    ): Boolean {
        val startsOver =
            when (player.repeatMode) {
                PlayerConstants.REPEAT_MODE_ONE -> true
                PlayerConstants.REPEAT_MODE_ALL -> player.mediaItemCount == 1
                else -> false
            }
        if (toMediaId == fromMediaId && !startsOver) return false
        return heard.also { heard = false }
    }
}
