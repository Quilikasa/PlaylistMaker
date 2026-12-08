package ru.quilikasa.playlistmaker.di

import android.media.MediaPlayer
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module
import ru.quilikasa.playlistmaker.presentation.library.FavoritesViewModel
import ru.quilikasa.playlistmaker.presentation.library.PlaylistsViewModel
import ru.quilikasa.playlistmaker.presentation.player.AudioplayerViewModel
import ru.quilikasa.playlistmaker.presentation.search.SearchViewModel
import ru.quilikasa.playlistmaker.presentation.settings.SettingsViewModel

val viewModelModule = module {

    viewModel { (trackUrl: String) ->
        AudioplayerViewModel(trackUrl, get(), get())
    }

    viewModel {
        SearchViewModel(get(), get())
    }

    viewModel {
        SettingsViewModel(get())
    }

    factory {
        MediaPlayer()
    }

    viewModel {
        FavoritesViewModel(get())
    }

    viewModel {
        PlaylistsViewModel()
    }
}