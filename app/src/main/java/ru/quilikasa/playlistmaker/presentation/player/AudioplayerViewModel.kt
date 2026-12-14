package ru.quilikasa.playlistmaker.presentation.player

import android.media.MediaPlayer
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import ru.quilikasa.playlistmaker.domain.api.FavoriteInteractor
import ru.quilikasa.playlistmaker.domain.api.SongsInteractor
import ru.quilikasa.playlistmaker.domain.models.Track
import java.text.SimpleDateFormat
import java.util.Locale

class AudioplayerViewModel(private val track: Track,
                           private val mediaPlayer: MediaPlayer,
                           private val favoriteInteractor: FavoriteInteractor,
                           private val songsInteractor: SongsInteractor,
) : ViewModel() {

    private val formatter = SimpleDateFormat("mm:ss", Locale.getDefault())

    private val uiStateLiveData = MutableLiveData(PlayerState())
    fun observeUiState(): LiveData<PlayerState> = uiStateLiveData

    private var timerJob: Job? = null

    private var prepareJob: Job? = null
    @Volatile
    private var isPreparing = false

    init {
        preparePlayer()
        viewModelScope.launch {
            songsInteractor.getSongById(track.trackId).collect {
                updateFavorite(it?.isFavorite ?: false)
            }
        }
    }

    private fun updateState(transform: (PlayerState) -> PlayerState) {
        val current = uiStateLiveData.value ?: PlayerState()
        uiStateLiveData.value = transform(current)
    }

    private fun updatePlayerState(state: Int) =
        updateState { it.copy(playerState = state) }

    private fun updateProgress(time: String) =
        updateState { it.copy(progressTime = time) }

    private fun updateFavorite(isFavorite: Boolean) =
        updateState { it.copy(isFavorite = isFavorite) }

    private fun preparePlayer() {
        if (isPreparing) return
        isPreparing = true
        prepareJob?.cancel()

        mediaPlayer.setOnPreparedListener {
            isPreparing = false
            updatePlayerState(STATE_PREPARED)
        }
        mediaPlayer.setOnCompletionListener {
            updatePlayerState(STATE_PREPARED)
            updateProgress("00:00")
            timerJob?.cancel()
        }
        mediaPlayer.setOnErrorListener { _, what, extra ->
            isPreparing = false
            updatePlayerState(STATE_DEFAULT)
            updateProgress("00:00")
            timerJob?.cancel()
            true
        }

        prepareJob = viewModelScope.launch {
            try {
                withContext(Dispatchers.IO) {
                    mediaPlayer.reset()
                    mediaPlayer.setDataSource(track.previewUrl)
                }
                mediaPlayer.prepareAsync()
            } catch (e: Exception) {
                isPreparing = false
                updatePlayerState(STATE_DEFAULT)
                updateProgress("00:00")
            }
        }
    }

    private fun startPlayer() {
        val state = uiStateLiveData.value?.playerState
        if (state != STATE_PREPARED && state != STATE_PAUSED) return

        try {
            mediaPlayer.start()
            updatePlayerState(STATE_PLAYING)
            startTimer()
        } catch (e: IllegalStateException) {
            updatePlayerState(STATE_DEFAULT)
            timerJob?.cancel()
        }
    }

    private fun getCurrentPlayerPosition(): String {
        return formatter.format(mediaPlayer.currentPosition)
    }

    private fun startTimer() {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while (mediaPlayer.isPlaying) {
                delay(300L)
                updateProgress(getCurrentPlayerPosition())
            }
        }
    }

    fun pausePlayer() {
        try {
            if (mediaPlayer.isPlaying) {
                mediaPlayer.pause()
            }
            updatePlayerState(STATE_PAUSED)
        } catch (e: IllegalStateException) {
            updatePlayerState(STATE_DEFAULT)
        } finally {
            timerJob?.cancel()
        }
    }

    fun playbackControl() {
        when(uiStateLiveData.value?.playerState) {
            STATE_PLAYING -> {
                pausePlayer()
            }
            STATE_PREPARED, STATE_PAUSED -> {
                startPlayer()
            }
            STATE_DEFAULT -> {
                preparePlayer()
            }
        }
    }

    fun onFavoriteClicked() {
        viewModelScope.launch {
            if (uiStateLiveData.value?.isFavorite == true) {
                favoriteInteractor.deleteTrackFromFavorite(track)
                updateFavorite(false)
            } else {
                favoriteInteractor.addTrackToFavorite(track.copy(isFavorite = true))
                updateFavorite(true)
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        mediaPlayer.release()
        timerJob?.cancel()
        prepareJob?.cancel()
    }

    companion object {
        const val STATE_DEFAULT = 0
        const val STATE_PREPARED = 1
        const val STATE_PLAYING = 2
        const val STATE_PAUSED = 3
    }
}