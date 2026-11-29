/* Local fallback bindings used when the Rust uniffi artifacts are unavailable.
 * Copyright (C) 2026 Kingkor Roy Tirtho and Spotube Contributors
 * SPDX-License-Identifier: AGPL-3.0-or-later
 */
package uniffi.compose_app

/**
 * Drop-in source-level fallback for the generated `uniffi.compose_app` API.
 * Local-file tag reading/writing degrades gracefully; playback and streaming
 * are unaffected. Replace this file with the generated bindings when the
 * Rust toolchain is available.
 */
data class AudioMetadata(
    val title: String? = null,
    val artists: List<String> = emptyList(),
    val album: String? = null,
    val durationMs: Long = 0,
    val trackNumber: Int? = null,
    val discNumber: Int? = null,
    val coverBytes: ByteArray? = null,
) {
    override fun equals(other: Any?): Boolean = this === other
    override fun hashCode(): Int = System.identityHashCode(this)
}

sealed class AudioTagException(message: String) : Exception(message) {
    class AccessDenied : AudioTagException("Access denied")
    class InvalidTag(message: String = "Invalid audio tag") : AudioTagException(message)
    class UnsupportedFormat(message: String = "Unsupported audio format") : AudioTagException(message)
    class UnsupportedCover(message: String = "Unsupported cover image") : AudioTagException(message)
}

fun readAudioMetadata(path: String): AudioMetadata =
    throw AudioTagException.UnsupportedFormat("Native metadata reader is unavailable: $path")

fun readAudioMetadataFromDescriptor(fd: Int, fileName: String): AudioMetadata =
    throw AudioTagException.UnsupportedFormat("Native metadata reader is unavailable: $fileName")

fun writeAudioMetadata(
    path: String,
    title: String,
    artists: String,
    album: String?,
    track: Int?,
    disc: Int?,
    cover: ByteArray?,
): Unit = throw AudioTagException.UnsupportedFormat("Native metadata writer is unavailable: $path")

fun writeAudioMetadataToDescriptor(
    fd: Int,
    fileName: String,
    title: String,
    artists: String,
    album: String?,
    track: Int?,
    disc: Int?,
    cover: ByteArray?,
): Unit = throw AudioTagException.UnsupportedFormat("Native metadata writer is unavailable: $fileName")

class DiscordRpcClient(private val clientId: String) {
    private var connected = false
    fun connect() { connected = true }
    fun isConnected(): Boolean = connected
    fun disconnect() { connected = false }
    fun updatePresence(
        title: String,
        artist: String,
        album: String,
        coverUrl: String,
        positionMs: Long,
        durationMs: Long,
    ) = Unit
    fun clearPresence() = Unit
}
