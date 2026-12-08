package ru.quilikasa.playlistmaker.presentation.library

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import ru.quilikasa.playlistmaker.domain.api.FavoriteInteractor

class FavoritesViewModel(private val favoriteInteractor: FavoriteInteractor) : ViewModel() {

    private val uiStateLiveData = MutableLiveData<FavoritesState>()
    fun observeUiState(): LiveData<FavoritesState> = uiStateLiveData

    init {
        getFavorites()
    }

    private fun getFavorites() {
        viewModelScope.launch {
            favoriteInteractor
                .favoriteTracks()
                .collect {
                    if(it.isEmpty()) {
                        uiStateLiveData.postValue(FavoritesState.Empty)
                    } else {
                        uiStateLiveData.postValue(FavoritesState.Success(it))
                    }
                }
        }
    }
}