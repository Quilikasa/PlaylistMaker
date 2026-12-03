package ru.quilikasa.playlistmaker.data.network

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import ru.quilikasa.playlistmaker.data.NetworkClient
import ru.quilikasa.playlistmaker.data.dto.Response
import ru.quilikasa.playlistmaker.data.dto.SearchSongsRequest

class RetrofitNetworkClient(private val apiService: ItunesApiService) : NetworkClient {

    override suspend fun doRequest(dto: Any): Response {
        if (dto is SearchSongsRequest) {
            return withContext(Dispatchers.IO) {
                try {
                    val response = apiService.searchSongs(dto.trackName)
                    response.apply { resultCode = 200 }
                } catch (e: Throwable) {
                    Response().apply { resultCode = 500 }
                }
            }
        } else {
            return Response().apply { resultCode = 400 }
        }
    }
}