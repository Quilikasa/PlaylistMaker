package ru.quilikasa.playlistmaker.domain.impl

import kotlinx.coroutines.flow.Flow
import ru.quilikasa.playlistmaker.domain.api.SongsInteractor
import ru.quilikasa.playlistmaker.domain.api.SongsRepository
import ru.quilikasa.playlistmaker.domain.models.SearchSongsResult
import ru.quilikasa.playlistmaker.domain.models.Track

class SongsInteractorImpl(private val repository: SongsRepository) : SongsInteractor {

    override fun searchSongs(trackName: String): Flow<SearchSongsResult> {
        return repository.searchSongs(trackName)
    }

    override fun getSongById(id: Long): Flow<Track?> {
        return repository.getSongById(id)
    }
}