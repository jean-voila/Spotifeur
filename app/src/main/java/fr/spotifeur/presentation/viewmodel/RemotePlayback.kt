package fr.spotifeur.presentation.viewmodel

data class RemotePlayback(val isPlaying: Boolean, val positionMs: Long, val durationMs: Long, val index: Int)
