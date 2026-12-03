package ru.quilikasa.playlistmaker.domain.impl

import kotlinx.coroutines.flow.Flow
import ru.quilikasa.playlistmaker.domain.api.SongsInteractor
import ru.quilikasa.playlistmaker.domain.api.SongsRepository
import ru.quilikasa.playlistmaker.domain.models.SearchSongsResult

class SongsInteractorImpl(private val repository: SongsRepository) : SongsInteractor {

    override fun searchSongs(trackName: String): Flow<SearchSongsResult> {
        return repository.searchSongs(trackName)
    }
}