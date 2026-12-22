package org.HiFi.lyrics.parser

import org.HiFi.lyrics.HiFiLyrics
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class LrcTextParserTest {
    @Test
    fun parseSyncedLyrics_convertsOneTwoAndThreeDigitFractionsAccurately() {
        val lrc =
            """
            [00:21.2]One digit fraction
            [00:27.89]Two digit fraction
            [00:21.252]Three digit fraction
            """.trimIndent()

        val parsed = parseSyncedLyrics(lrc)
        val lines = parsed.lyrics?.lines.orEmpty()

        assertEquals("LINE_SYNCED", parsed.lyrics?.syncType)
        assertEquals(3, lines.size)
        // Sorted by startTimeMs: 21200, 21252, 27890
        assertEquals("21200", lines[0].startTimeMs)
        assertEquals("One digit fraction", lines[0].words)
        assertEquals("21252", lines[1].startTimeMs)
        assertEquals("Three digit fraction", lines[1].words)
        assertEquals("27890", lines[2].startTimeMs)
        assertEquals("Two digit fraction", lines[2].words)
    }

    @Test
    fun parseSyncedLyrics_handlesBlankLinesEmptyTimestampTextAndUnicode() {
        val lrc =
            """

            [00:05.50]夜に駆ける &amp; Cinta 🎵
            [00:10.00]
            [00:15.05]   Halo Dunia

            """.trimIndent()

        val parsed = parseSyncedLyrics(lrc)
        val lines = parsed.lyrics?.lines.orEmpty()

        assertEquals(3, lines.size)
        assertEquals("5500", lines[0].startTimeMs)
        assertEquals("夜に駆ける & Cinta 🎵", lines[0].words)
        assertEquals("10000", lines[1].startTimeMs)
        assertEquals("♫", lines[1].words)
        assertEquals("15050", lines[2].startTimeMs)
        assertEquals("Halo Dunia", lines[2].words)
    }

    @Test
    fun parseSyncedLyrics_withoutTimestampsYieldsEmptyLinesSoPlainFallbackApplies() {
        val plainText = "Baris satu tanpa timestamp\nBaris dua tanpa timestamp"
        val syncedAttempt = parseSyncedLyrics(plainText)
        assertTrue(syncedAttempt.lyrics?.lines.isNullOrEmpty())

        val fallback = parseUnsyncedLyrics(plainText)
        assertEquals("UNSYNCED", fallback.lyrics?.syncType)
        assertEquals(2, fallback.lyrics?.lines?.size)
        assertEquals("Baris satu tanpa timestamp", fallback.lyrics?.lines?.get(0)?.words)
    }

    @Test
    fun isValidYouTubeVideoId_validatesStrictElevenCharFormat() {
        assertTrue(HiFiLyrics.isValidYouTubeVideoId("7Jm2Il2U-c0"))
        assertTrue(HiFiLyrics.isValidYouTubeVideoId("jfKfPfyJRdk"))
        assertFalse(HiFiLyrics.isValidYouTubeVideoId("../secret11"))
        assertFalse(HiFiLyrics.isValidYouTubeVideoId("short"))
        assertFalse(HiFiLyrics.isValidYouTubeVideoId("toolongvideoid123"))
        assertFalse(HiFiLyrics.isValidYouTubeVideoId("bad?id=1234"))
    }
}

