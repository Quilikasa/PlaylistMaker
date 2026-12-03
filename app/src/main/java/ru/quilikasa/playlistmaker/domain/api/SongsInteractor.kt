package ru.quilikasa.playlistmaker.domain.api

import kotlinx.coroutines.flow.Flow
import ru.quilikasa.playlistmaker.domain.models.SearchSongsResult

interface SongsInteractor {
    fun searchSongs(trackName: String) : Flow<SearchSongsResult>
}