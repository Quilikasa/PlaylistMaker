package ru.quilikasa.playlistmaker.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ru.quilikasa.playlistmaker.data.converters.TrackDbConvertor
import ru.quilikasa.playlistmaker.data.db.AppDatabase
import ru.quilikasa.playlistmaker.data.db.entity.TrackEntity
import ru.quilikasa.playlistmaker.domain.api.FavoriteRepository
import ru.quilikasa.playlistmaker.domain.models.Track

class FavoriteRepositoryImpl(private val appDatabase: AppDatabase,
                             private val convertor: TrackDbConvertor,
) : FavoriteRepository {

    override suspend fun addTrackToFavorite(track: Track) {
        appDatabase.tracksDao().insertFavoriteTrack(convertor.mapToEntity(track))
    }

    override suspend fun deleteTrackFromFavorite(track: Track) {
        appDatabase.tracksDao().deleteFavoriteTrack(convertor.mapToEntity(track))
    }

    override fun favoriteTracks(): Flow<List<Track>> = flow {
        val tracks = appDatabase.tracksDao().getFavoriteTracks().toMutableList()
        tracks.sortByDescending { it.viewDate }
        emit(convertFromTrackEntitiesToDomain(tracks))
    }

    private fun convertFromTrackEntitiesToDomain(trackEntities: List<TrackEntity>): List<Track> {
        return trackEntities.map { convertor.mapToDomain(it) }
    }
}