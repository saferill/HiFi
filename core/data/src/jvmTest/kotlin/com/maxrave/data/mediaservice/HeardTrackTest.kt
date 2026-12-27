package com.maxrave.data.mediaservice

import com.maxrave.domain.data.player.PlayerConstants
import com.maxrave.domain.mediaservice.player.MediaPlayerInterface
import java.lang.reflect.Proxy
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class HeardTrackTest {
    private var playing = false
    private var repeatMode = PlayerConstants.REPEAT_MODE_OFF
    private var queueSize = 5

    private val player =
        Proxy.newProxyInstance(
            MediaPlayerInterface::class.java.classLoader,
            arrayOf(MediaPlayerInterface::class.java),
        ) { _, method, _ ->
            when (method.name) {
                "isPlaying" -> playing
                "getRepeatMode" -> repeatMode
                "getMediaItemCount" -> queueSize
                else -> error("Unexpected player call: ${method.name}")
            }
        } as MediaPlayerInterface

    @Test
    fun unheardTrackDoesNotCountOnTransition() {
        val tracker = HeardTrack(player)
        tracker.onTick()
        assertFalse(tracker.onTransition("a", "b"))
    }

    @Test
    fun heardTrackCountsOnceOnNextTrack() {
        val tracker = HeardTrack(player)
        playing = true
        tracker.onTick()
        assertTrue(tracker.onTransition("a", "b"))
        assertFalse(tracker.onTransition("b", "c"))
    }

    @Test
    fun sameTrackReloadDoesNotEndListenUnlessRepeatOne() {
        val tracker = HeardTrack(player)
        playing = true
        tracker.onTick()
        assertFalse(tracker.onTransition("a", "a"))
        repeatMode = PlayerConstants.REPEAT_MODE_ONE
        assertTrue(tracker.onTransition("a", "a"))
    }
}
