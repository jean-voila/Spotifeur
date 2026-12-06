package fr.spotifeur.presentation.viewmodel

import fr.spotifeur.SpotifeurModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

@Suppress("UNUSED_PARAMETER")
class CastController(model: SpotifeurModel, toast: (String) -> Unit) {
    val remotePlayback = MutableStateFlow<RemotePlayback?>(null).asStateFlow()
    val isRemotePlaybackActive = MutableStateFlow(false).asStateFlow()

    fun togglePlayback() = Unit
    fun next() = Unit
    fun previous() = Unit
    fun seek(positionMs: Long) = Unit
}
