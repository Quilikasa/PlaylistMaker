package ru.quilikasa.playlistmaker.presentation.library

import ru.quilikasa.playlistmaker.domain.models.Track

sealed class FavoritesState {
    data class Success(val tracks: List<Track>) : FavoritesState()
    object Empty : FavoritesState()
}