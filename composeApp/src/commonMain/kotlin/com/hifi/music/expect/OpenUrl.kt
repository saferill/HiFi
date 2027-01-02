package com.hifi.music.expect

expect fun openUrl(url: String)

expect fun shareUrl(
    title: String,
    url: String,
)

expect fun openAppLinksSettings(): Boolean