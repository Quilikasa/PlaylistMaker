package ru.quilikasa.playlistmaker.presentation.search

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ru.quilikasa.playlistmaker.domain.api.HistoryInteractor
import ru.quilikasa.playlistmaker.domain.api.SongsInteractor
import ru.quilikasa.playlistmaker.domain.models.SearchSongsResult
import ru.quilikasa.playlistmaker.domain.models.Track

class SearchViewModel(private val songsInteractor: SongsInteractor,
                      private val historyInteractor: HistoryInteractor) : ViewModel() {

    companion object {
        private const val SEARCH_DEBOUNCE_DELAY = 2000L
    }

    private val stateLiveData = MutableLiveData<SearchState>()
    fun observeState(): LiveData<SearchState> = stateLiveData

    private var searchText: String = ""

    private var searchJob: Job? = null

    init {
        val history = historyInteractor.getTracks()
        if (history.isEmpty()) {
            updateState(SearchState.EmptyScreen)
        } else {
            updateState(SearchState.History(history))
        }
    }

    private val songsConsumer = object : SongsInteractor.SongsConsumer {
        override fun consume(result: SearchSongsResult) {
            when(result) {
                is SearchSongsResult.Success -> updateState(SearchState.Success(result.tracks))
                is SearchSongsResult.Error -> updateState(SearchState.Error(result.errorCode))
                is SearchSongsResult.Empty -> updateState((SearchState.EmptySearch))
            }
        }
    }

    fun searchDebounce(newSearchText: String) {
        if(newSearchText.isEmpty() || searchText == newSearchText) return
        updateState(SearchState.Loading)
        searchText = newSearchText
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(SEARCH_DEBOUNCE_DELAY)
            searchRequest()
        }
    }

    fun retrySearch() {
        if(searchText.isEmpty()) return
        updateState(SearchState.Loading)
        searchJob?.cancel()
        searchRequest()
    }

    private fun searchRequest() {
        Log.d("SearchViewModel", "Start searchRequest with text = $searchText")
        songsInteractor.searchSongs(searchText, songsConsumer)
    }

    private fun updateState(state: SearchState) {
        stateLiveData.postValue(state)
    }

    fun clearHistory() {
        historyInteractor.clearTracks()
        updateState((SearchState.EmptyScreen))
    }

    fun addTrackToHistory(newTrack: Track) {
        historyInteractor.addTrack(newTrack)
    }

    fun clearSearch() {
        searchText = ""
        val history = historyInteractor.getTracks()
        if (history.isEmpty()) {
            updateState(SearchState.EmptyScreen)
        } else {
            updateState(SearchState.History(history))
        }
    }
}