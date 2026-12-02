package ru.quilikasa.playlistmaker.data.network

import retrofit2.http.GET
import retrofit2.http.Query
import ru.quilikasa.playlistmaker.data.dto.SearchSongsResponse

interface ItunesApiService {

    @GET("/search?entity=song")
    suspend fun searchSongs(@Query("term") text: String) : SearchSongsResponse

    companion object {
        const val BASE_URL = "https://itunes.apple.com"
    }
}