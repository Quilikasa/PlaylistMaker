package ru.quilikasa.playlistmaker.domain.impl

import kotlinx.coroutines.flow.Flow
import ru.quilikasa.playlistmaker.domain.api.FavoriteInteractor
import ru.quilikasa.playlistmaker.domain.api.FavoriteRepository
import ru.quilikasa.playlistmaker.domain.models.Track

class FavoriteInteractorImpl(private val repository: FavoriteRepository) : FavoriteInteractor {

    override suspend fun addTrackToFavorite(track: Track) {
        repository.addTrackToFavorite(track.copy(viewDate = System.currentTimeMillis()))
    }

    override suspend fun deleteTrackFromFavorite(track: Track) {
        repository.deleteTrackFromFavorite(track)
    }

    override fun favoriteTracks(): Flow<List<Track>> {
        return repository.favoriteTracks()
    }
}