package com.hifi.music.utils

import com.maxrave.domain.data.model.browse.album.Track
import com.maxrave.domain.data.model.searchResult.songs.Artist
import com.maxrave.domain.data.model.searchResult.songs.Thumbnail
import kotlinx.datetime.LocalDate
import kotlinx.datetime.TimeZone
import kotlinx.datetime.number
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonElement
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive
import kotlinx.serialization.json.contentOrNull

private val lenientJson =
    Json {
        ignoreUnknownKeys = true
        isLenient = true
    }

@Serializable
data class RemoteRadioStation(
    val id: String = "",
    val title: String = "",
    val subtitle: String = "LIVE",
    val thumbnail: String = "",
    val videoId: String = "",
    val streamUrl: String = "",
) {
    fun toTrack(): Track {
        val effectiveId = videoId.ifBlank { streamUrl.ifBlank { id } }
        return Track(
            album = null,
            artists = listOf(Artist(id = null, name = subtitle.ifBlank { "LIVE" })),
            duration = "LIVE",
            durationSeconds = 0,
            isAvailable = true,
            isExplicit = false,
            likeStatus = "INDIFFERENT",
            thumbnails =
                if (thumbnail.isNotBlank()) {
                    listOf(Thumbnail(url = thumbnail, width = 544, height = 544))
                } else {
                    emptyList()
                },
            title = title,
            videoId = effectiveId,
            videoType = "LIVE",
            category = "LIVE",
            feedbackTokens = null,
            resultType = "LIVE",
            year = null,
        )
    }
}

fun parseRemoteRadioStations(rawJson: String?): List<RemoteRadioStation> {
    if (rawJson.isNullOrBlank() || rawJson == "[]") return emptyList()
    val array = runCatching { lenientJson.parseToJsonElement(rawJson) }.getOrNull() as? JsonArray ?: return emptyList()
    return array.mapNotNull { element ->
        runCatching { lenientJson.decodeFromJsonElement(RemoteRadioStation.serializer(), element) }
            .getOrNull()
            ?.takeIf { it.title.isNotBlank() && (it.videoId.isNotBlank() || it.streamUrl.isNotBlank()) }
    }
}

/**
 * Resolves an optional special-day or remote greeting suffix to append after the time-of-day
 * greeting (e.g. "Selamat Pagi • Dirgahayu Indonesia 🇮🇩").
 *
 * Priority:
 * 1. Remote override from `remote-config.json` (`greeting` block in HiFi-files).
 * 2. Country-accurate national/religious/global holiday based on the device's local [date] and
 *    [timeZoneId] (so Indonesian users with an English system locale still get Indonesian holidays).
 */
fun resolveSmartGreetingSuffix(
    date: LocalDate,
    languageTag: String,
    regionCode: String,
    remoteGreetingRaw: String?,
    timeZoneId: String = runCatching { TimeZone.currentSystemDefault().id }.getOrDefault(""),
): String? {
    val lang = languageTag.lowercase().substringBefore('-').substringBefore('_')
    val isIndonesianLang = lang == "id" || lang == "in"
    val country = detectCountryFromTimeZoneOrRegion(timeZoneId, regionCode)

    // 1. Check remote greeting from HiFi-files first
    parseRemoteGreeting(remoteGreetingRaw, date, lang, country)?.let { return it }

    val monthDay =
        "${date.month.number.toString().padStart(2, '0')}-${date.dayOfMonth.toString().padStart(2, '0')}"

    // 2. Check Hijri calendar (Ramadan & Eid) via JVM/Android java.time.chrono.HijrahDate
    resolveHijriGreeting(isIndonesianLang || country == "ID")?.let { return it }

    // 3. Global observances
    when (monthDay) {
        "01-01" -> return if (isIndonesianLang || country == "ID") "Selamat Tahun Baru 🎉" else "Happy New Year 🎉"
        "06-21" -> return if (isIndonesianLang || country == "ID") "Selamat Hari Musik Sedunia 🎧" else "Happy World Music Day 🎧"
        "12-25" -> return if (isIndonesianLang || country == "ID") "Selamat Hari Natal 🎄" else "Merry Christmas 🎄"
    }

    // 4. Country-specific National Days based on local timezone/country
    return when (country) {
        "ID" ->
            when (monthDay) {
                "03-09" -> if (isIndonesianLang) "Selamat Hari Musik Nasional 🎵" else "Happy National Music Day 🎵"
                "04-21" -> if (isIndonesianLang) "Selamat Hari Kartini" else "Happy Kartini Day"
                "05-02" -> if (isIndonesianLang) "Selamat Hari Pendidikan Nasional" else "Happy National Education Day"
                "06-01" -> if (isIndonesianLang) "Selamat Hari Lahir Pancasila" else "Happy Pancasila Day"
                "08-17" -> if (isIndonesianLang) "Dirgahayu Indonesia 🇮🇩" else "Happy Indonesian Independence Day 🇮🇩"
                "10-02" -> if (isIndonesianLang) "Selamat Hari Batik Nasional" else "Happy National Batik Day"
                "10-28" -> if (isIndonesianLang) "Selamat Hari Sumpah Pemuda" else "Happy Youth Pledge Day"
                "11-10" -> if (isIndonesianLang) "Selamat Hari Pahlawan" else "Happy Heroes' Day"
                else -> null
            }

        "MY" -> if (monthDay == "08-31") "Selamat Hari Kebangsaan 🇲🇾" else null
        "SG" -> if (monthDay == "08-09") "Happy National Day 🇸🇬" else null
        "US" -> if (monthDay == "07-04") "Happy Independence Day 🇺🇸" else null
        "JP" -> if (monthDay == "02-11") "建国記念の日 🇯🇵" else null
        "KR" -> if (monthDay == "08-15") "광복절 🇰🇷" else null
        "IN" -> if (monthDay == "08-15") "Happy Independence Day 🇮🇳" else null
        "PH" -> if (monthDay == "06-12") "Happy Independence Day 🇵🇭" else null
        "VN" -> if (monthDay == "09-02") "Chúc mừng Quốc khánh 🇻🇳" else null
        "TH" -> if (monthDay == "12-05") "Happy National Day 🇹🇭" else null
        "FR" -> if (monthDay == "07-14") "Bonne Fête Nationale 🇫🇷" else null
        "DE" -> if (monthDay == "10-03") "Tag der Deutschen Einheit 🇩🇪" else null
        "BR" -> if (monthDay == "09-07") "Feliz Dia da Independência 🇧🇷" else null
        "TR" -> if (monthDay == "10-29") "Cumhuriyet Bayramımız Kutlu Olsun 🇹🇷" else null
        "SA" -> if (monthDay == "09-23") "Happy Saudi National Day 🇸🇦" else null
        else -> null
    }
}

private fun detectCountryFromTimeZoneOrRegion(
    timeZoneId: String,
    fallbackRegion: String,
): String {
    val tz = timeZoneId.lowercase()
    return when {
        tz in setOf("asia/jakarta", "asia/pontianak", "asia/makassar", "asia/jayapura", "asia/ujung_pandang") -> "ID"
        tz in setOf("asia/kuala_lumpur", "asia/kuching") -> "MY"
        tz == "asia/singapore" -> "SG"
        tz == "asia/tokyo" -> "JP"
        tz == "asia/seoul" -> "KR"
        tz in setOf("asia/kolkata", "asia/calcutta") -> "IN"
        tz == "asia/manila" -> "PH"
        tz in setOf("asia/ho_chi_minh", "asia/saigon") -> "VN"
        tz == "asia/bangkok" -> "TH"
        tz == "europe/paris" -> "FR"
        tz == "europe/berlin" -> "DE"
        tz == "europe/istanbul" -> "TR"
        tz == "asia/riyadh" -> "SA"
        tz == "america/sao_paulo" -> "BR"
        tz.startsWith("america/") && fallbackRegion.equals("US", ignoreCase = true) -> "US"
        else -> fallbackRegion.uppercase()
    }
}

private fun parseRemoteGreeting(
    raw: String?,
    date: LocalDate,
    lang: String,
    country: String,
): String? {
    if (raw.isNullOrBlank() || raw == "null" || raw == "{}") return null
    val element: JsonElement = runCatching { lenientJson.parseToJsonElement(raw) }.getOrNull() ?: return null
    when (element) {
        is JsonPrimitive -> return element.contentOrNull?.trim()?.takeIf { it.isNotEmpty() }
        is JsonObject -> {
            val fullDate =
                "${date.year}-${date.month.number.toString().padStart(2, '0')}-${date.dayOfMonth.toString().padStart(2, '0')}"
            val monthDay =
                "${date.month.number.toString().padStart(2, '0')}-${date.dayOfMonth.toString().padStart(2, '0')}"
            // Support date-scoped map under "dates": { "2026-03-20": { "id": "Selamat Idul Fitri" } }
            (element["dates"] as? JsonObject)?.let { datesObj ->
                val dayEntry = datesObj[fullDate] ?: datesObj[monthDay]
                if (dayEntry != null) {
                    pickLocalizedEntry(dayEntry, lang, country)?.let { return it }
                }
            }
            return pickLocalizedEntry(element, lang, country)
        }
        else -> return null
    }
}

private fun pickLocalizedEntry(
    element: JsonElement,
    lang: String,
    country: String,
): String? {
    if (element is JsonPrimitive) return element.contentOrNull?.trim()?.takeIf { it.isNotEmpty() }
    val obj = element as? JsonObject ?: return null
    val candidates =
        listOf(
            lang,
            if (lang == "in") "id" else if (lang == "id") "in" else lang,
            country.lowercase(),
            "en",
            "default",
        )
    for (key in candidates) {
        val text = (obj[key] as? JsonPrimitive)?.contentOrNull?.trim()
        if (!text.isNullOrEmpty()) return text
    }
    return null
}

private fun resolveHijriGreeting(isIndonesian: Boolean): String? =
    runCatching {
        val hijrahClass = Class.forName("java.time.chrono.HijrahDate")
        val nowMethod = hijrahClass.getMethod("now")
        val hijrahDate = nowMethod.invoke(null)
        val chronoFieldClass = Class.forName("java.time.temporal.ChronoField")
        val temporalFieldClass = Class.forName("java.time.temporal.TemporalField")
        val getMethod = hijrahClass.getMethod("get", temporalFieldClass)
        val monthField = chronoFieldClass.getField("MONTH_OF_YEAR").get(null)
        val dayField = chronoFieldClass.getField("DAY_OF_MONTH").get(null)
        val hijriMonth = getMethod.invoke(hijrahDate, monthField) as Int
        val hijriDay = getMethod.invoke(hijrahDate, dayField) as Int
        when {
            // Days 2..28 of Ramadan (Month 9) are guaranteed to be inside Ramadan regardless of +/-1 day moon sighting
            hijriMonth == 9 && hijriDay in 2..28 ->
                if (isIndonesian) "Selamat Menunaikan Ibadah Puasa 🌙" else "Ramadan Mubarak 🌙"
            // 1-2 Shawwal (Month 10): Eid al-Fitr
            hijriMonth == 10 && hijriDay in 1..2 ->
                if (isIndonesian) "Selamat Hari Raya Idul Fitri ✨" else "Eid Mubarak ✨"
            // 10 Dhu al-Hijjah (Month 12): Eid al-Adha
            hijriMonth == 12 && hijriDay == 10 ->
                if (isIndonesian) "Selamat Hari Raya Idul Adha ✨" else "Eid al-Adha Mubarak ✨"
            else -> null
        }
    }.getOrNull()

