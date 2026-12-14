package ru.quilikasa.playlistmaker.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ru.quilikasa.playlistmaker.data.converters.TrackDbConvertor
import ru.quilikasa.playlistmaker.data.db.dao.TracksDao
import ru.quilikasa.playlistmaker.data.dto.SearchSongsRequest
import ru.quilikasa.playlistmaker.data.dto.SearchSongsResponse
import ru.quilikasa.playlistmaker.domain.api.FavoriteRepository
import ru.quilikasa.playlistmaker.domain.api.SongsRepository
import ru.quilikasa.playlistmaker.domain.models.SearchSongsResult
import ru.quilikasa.playlistmaker.domain.models.Track

class SongsRepositoryImpl(private val networkClient: NetworkClient,
                          private val tracksDao: TracksDao,
                          private val favoriteRepository: FavoriteRepository,
                          private val convertor: TrackDbConvertor,
) : SongsRepository {

    override fun searchSongs(trackName: String): Flow<SearchSongsResult> = flow {
        try {
            val response = networkClient.doRequest(SearchSongsRequest(trackName))
            if (response.resultCode in 200..300) {
                if((response as SearchSongsResponse).results.isEmpty()) {
                    emit(SearchSongsResult.Empty)
                } else {
                    val favoriteTrackIds = favoriteRepository.getFavoriteTrackIds()

                    val tracks = response.results.map { Track(it.trackName, it.artistName, it.trackTimeMillis,
                            it.artworkUrl100, it.getCoverArtwork(), it.trackId, it.collectionName,
                            it.releaseDate, it.extractYearFromIsoDate(), it.primaryGenreName,
                            it.country, it.previewUrl, 0, favoriteTrackIds.contains(it.trackId)) }
                    emit(SearchSongsResult.Success(tracks))
                }
            } else {
                emit(SearchSongsResult.Error(response.resultCode))
            }
        } catch (e: Exception) {
            emit(SearchSongsResult.Error(-1))
        }
    }

    override fun getSongById(id: Long): Flow<Track?> = flow {
        val track = tracksDao.getTrackById(id)
        emit(track?.let { convertor.mapToDomain(it) })
    }
}