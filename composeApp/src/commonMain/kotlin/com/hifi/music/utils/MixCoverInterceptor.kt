package com.hifi.music.utils

import coil3.intercept.Interceptor
import coil3.request.ImageResult
import coil3.request.SuccessResult
import coil3.size.Dimension
import kotlin.io.encoding.Base64
import kotlin.io.encoding.ExperimentalEncodingApi

private val MIX_COVER = Regex("""(https://music\.youtube\.com/image/mixart\?r=)([\w-]+)(?:=|%3D)*(&.*)?""")

/** YouTube refuses sizes near 8000 px. */
private const val MIX_COVER_LIMIT = 2000

/** Protobuf wire tags for width (field 2) and height (field 3). */
private const val WIDTH: Byte = 0x10
private const val HEIGHT: Byte = 0x18

@OptIn(ExperimentalEncodingApi::class)
private val base64 = Base64.UrlSafe.withPadding(Base64.PaddingOption.ABSENT_OPTIONAL)

/**
 * Rewrites a YouTube Music mix cover (`image/mixart?r=...`) to request a square [px]x[px] render,
 * or returns null for any other [url].
 */
@OptIn(ExperimentalEncodingApi::class)
internal fun mixCoverUrl(
    url: String,
    px: Int,
): String? {
    if (px <= 0) return null
    val (start, drawn, more) = MIX_COVER.matchEntire(url)?.destructured ?: return null
    val bytes = runCatching { base64.decode(drawn) }.getOrNull() ?: return null
    val heightAt = bytes.pastSize(0, WIDTH) ?: return null
    val pictureAt = bytes.pastSize(heightAt, HEIGHT) ?: return null
    val size = sizeBytes(px.coerceAtMost(MIX_COVER_LIMIT))
    val sized = byteArrayOf(WIDTH) + size + HEIGHT + size + bytes.copyOfRange(pictureAt, bytes.size)
    return start + base64.encode(sized) + more
}

private fun ByteArray.pastSize(
    at: Int,
    field: Byte,
): Int? {
    if (getOrNull(at) != field) return null
    val last = (at + 1..lastIndex).firstOrNull { this[it] >= 0 } ?: return null
    return last + 1
}

private fun sizeBytes(size: Int): ByteArray {
    val bytes = mutableListOf<Byte>()
    var left = size
    while (left > 0x7f) {
        bytes += (left or 0x80).toByte()
        left = left shr 7
    }
    bytes += left.toByte()
    return bytes.toByteArray()
}

/**
 * Requests YouTube Music mix covers at the display slot size so headers stay sharp
 * and small cards avoid downloading oversized thumbnails.
 */
class MixCoverInterceptor : Interceptor {
    override suspend fun intercept(chain: Interceptor.Chain): ImageResult {
        val request = chain.request
        val url = (request.data as? String)?.takeIf(MIX_COVER::matches) ?: return chain.proceed()
        val size = chain.size
        val px =
            maxOf(
                (size.width as? Dimension.Pixels)?.px ?: 0,
                (size.height as? Dimension.Pixels)?.px ?: 0,
            ).coerceAtMost(MIX_COVER_LIMIT)
        val sized = mixCoverUrl(url, px)?.takeIf { it != url } ?: return chain.proceed()
        val result =
            chain
                .withRequest(
                    request
                        .newBuilder()
                        .data(sized)
                        .diskCacheKey(sized)
                        .memoryCacheKey(request.memoryCacheKey?.let { sized })
                        .build(),
                ).proceed()
        return if (result is SuccessResult) result else chain.proceed()
    }
}
