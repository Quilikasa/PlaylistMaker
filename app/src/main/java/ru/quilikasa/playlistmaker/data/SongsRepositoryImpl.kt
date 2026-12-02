package ru.quilikasa.playlistmaker.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import ru.quilikasa.playlistmaker.data.dto.SearchSongsRequest
import ru.quilikasa.playlistmaker.data.dto.SearchSongsResponse
import ru.quilikasa.playlistmaker.domain.api.SongsRepository
import ru.quilikasa.playlistmaker.domain.models.SearchSongsResult
import ru.quilikasa.playlistmaker.domain.models.Track

class SongsRepositoryImpl(private val networkClient: NetworkClient) : SongsRepository {

    override fun searchSongs(trackName: String): Flow<SearchSongsResult> = flow {
        try {
            val response = networkClient.doRequest(SearchSongsRequest(trackName))
            if (response.resultCode in 200..300) {
                if((response as SearchSongsResponse).results.isEmpty()) {
                    emit(SearchSongsResult.Empty)
                } else {
                    val tracks = response.results.map { Track(it.trackName, it.artistName, it.trackTimeMillis,
                            it.artworkUrl100, it.getCoverArtwork(), it.trackId, it.collectionName,
                            it.releaseDate, it.extractYearFromIsoDate(), it.primaryGenreName,
                            it.country, it.previewUrl, 0) }
                    emit(SearchSongsResult.Success(tracks))
                }
            } else {
                emit(SearchSongsResult.Error(response.resultCode))
            }
        } catch (e: Exception) {
            emit(SearchSongsResult.Error(-1))
        }
    }
}