package ru.quilikasa.playlistmaker.domain.api

import kotlinx.coroutines.flow.Flow
import ru.quilikasa.playlistmaker.domain.models.Track

interface HistoryRepository {

    fun addTrack(newTrack: Track)
    fun getTracks(): Flow<List<Track>>
    fun clearTracks()
}