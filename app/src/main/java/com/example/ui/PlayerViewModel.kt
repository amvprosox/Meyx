package com.example.ui

import android.content.ComponentName
import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.session.MediaBrowser
import androidx.media3.session.SessionToken
import com.example.service.MeyxPlayerService
import com.google.common.util.concurrent.ListenableFuture
import com.google.common.util.concurrent.MoreExecutors
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PlayerViewModel : ViewModel() {
    private var browserFuture: ListenableFuture<MediaBrowser>? = null
    private var browser: MediaBrowser? = null

    private val _currentMediaItem = MutableStateFlow<MediaItem?>(null)
    val currentMediaItem: StateFlow<MediaItem?> = _currentMediaItem.asStateFlow()

    private val _isPlaying = MutableStateFlow(false)
    val isPlaying: StateFlow<Boolean> = _isPlaying.asStateFlow()
    
    private val _currentPosition = MutableStateFlow(0L)
    val currentPosition: StateFlow<Long> = _currentPosition.asStateFlow()

    private val _duration = MutableStateFlow(0L)
    val duration: StateFlow<Long> = _duration.asStateFlow()

    fun initialize(context: Context) {
        val sessionToken = SessionToken(
            context,
            ComponentName(context, MeyxPlayerService::class.java)
        )

        browserFuture = MediaBrowser.Builder(context, sessionToken).buildAsync()
        browserFuture?.addListener(
            {
                browser = browserFuture?.get()
                setupBrowserListener()
            },
            MoreExecutors.directExecutor()
        )
    }

    private fun setupBrowserListener() {
        val currentBrowser = browser ?: return
        
        currentBrowser.addListener(object : Player.Listener {
            override fun onMediaItemTransition(mediaItem: MediaItem?, reason: Int) {
                _currentMediaItem.value = mediaItem
            }

            override fun onIsPlayingChanged(isPlaying: Boolean) {
                _isPlaying.value = isPlaying
            }
        })
        
        _currentMediaItem.value = currentBrowser.currentMediaItem
        _isPlaying.value = currentBrowser.isPlaying
    }

    fun play() {
        browser?.play()
    }

    fun pause() {
        browser?.pause()
    }

    fun skipToNext() {
        browser?.seekToNextMediaItem()
    }

    fun skipToPrevious() {
        browser?.seekToPreviousMediaItem()
    }
    
    fun seekTo(position: Long) {
        browser?.seekTo(position)
    }

    override fun onCleared() {
        super.onCleared()
        browserFuture?.let { MediaBrowser.releaseFuture(it) }
    }
}
