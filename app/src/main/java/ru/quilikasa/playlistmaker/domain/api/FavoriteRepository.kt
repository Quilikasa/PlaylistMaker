package ru.quilikasa.playlistmaker.domain.api

import kotlinx.coroutines.flow.Flow
import ru.quilikasa.playlistmaker.domain.models.Track

interface FavoriteRepository {
    suspend fun addTrackToFavorite(track: Track)
    suspend fun deleteTrackFromFavorite(track: Track)
    fun favoriteTracks(): Flow<List<Track>>
    suspend fun getFavoriteTrackIds(): List<Long>
}