package ru.quilikasa.playlistmaker.data

import ru.quilikasa.playlistmaker.data.dto.Response

interface NetworkClient {
    suspend fun doRequest(dto: Any): Response
}