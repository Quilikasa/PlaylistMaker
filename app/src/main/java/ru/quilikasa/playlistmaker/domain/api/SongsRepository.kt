package ru.quilikasa.playlistmaker.domain.api

import kotlinx.coroutines.flow.Flow
import ru.quilikasa.playlistmaker.domain.models.SearchSongsResult

interface SongsRepository {
    fun searchSongs(trackName: String): Flow<SearchSongsResult>
}