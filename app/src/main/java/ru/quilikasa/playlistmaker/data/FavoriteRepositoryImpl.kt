package ru.quilikasa.playlistmaker.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ru.quilikasa.playlistmaker.data.converters.TrackDbConvertor
import ru.quilikasa.playlistmaker.data.db.dao.TracksDao
import ru.quilikasa.playlistmaker.data.db.entity.TrackEntity
import ru.quilikasa.playlistmaker.domain.api.FavoriteRepository
import ru.quilikasa.playlistmaker.domain.models.Track

class FavoriteRepositoryImpl(private val tracksDao: TracksDao,
                             private val convertor: TrackDbConvertor,
) : FavoriteRepository {

    override suspend fun addTrackToFavorite(track: Track) {
        tracksDao.insertFavoriteTrack(convertor.mapToEntity(track))
    }

    override suspend fun deleteTrackFromFavorite(track: Track) {
        tracksDao.deleteFavoriteTrack(convertor.mapToEntity(track))
    }

    override fun favoriteTracks(): Flow<List<Track>> = flow {
        val tracks = tracksDao.getFavoriteTracks().toMutableList()
        tracks.sortByDescending { it.viewDate }
        emit(convertFromTrackEntitiesToDomain(tracks))
    }

    override suspend fun getFavoriteTrackIds(): List<Long> {
        return tracksDao.getFavoriteTrackIds()
    }

    private fun convertFromTrackEntitiesToDomain(trackEntities: List<TrackEntity>): List<Track> {
        return trackEntities.map { convertor.mapToDomain(it) }
    }
}