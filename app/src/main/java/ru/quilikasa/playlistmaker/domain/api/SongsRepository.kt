package ru.quilikasa.playlistmaker.domain.api

import kotlinx.coroutines.flow.Flow
import ru.quilikasa.playlistmaker.domain.models.SearchSongsResult
import ru.quilikasa.playlistmaker.domain.models.Track

interface SongsRepository {
    fun searchSongs(trackName: String): Flow<SearchSongsResult>
    fun getSongById(id: Long): Flow<Track?>
}