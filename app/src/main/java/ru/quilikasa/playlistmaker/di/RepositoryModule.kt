package ru.quilikasa.playlistmaker.di

import org.koin.core.qualifier.named
import org.koin.dsl.module
import ru.quilikasa.playlistmaker.data.FavoriteRepositoryImpl
import ru.quilikasa.playlistmaker.data.HistoryRepositoryImpl
import ru.quilikasa.playlistmaker.data.SettingsRepositoryImpl
import ru.quilikasa.playlistmaker.data.SongsRepositoryImpl
import ru.quilikasa.playlistmaker.data.converters.TrackDbConvertor
import ru.quilikasa.playlistmaker.domain.api.FavoriteRepository
import ru.quilikasa.playlistmaker.domain.api.HistoryRepository
import ru.quilikasa.playlistmaker.domain.api.SettingsRepository
import ru.quilikasa.playlistmaker.domain.api.SongsRepository

val repositoryModule = module {

    single<HistoryRepository> {
        HistoryRepositoryImpl(get(named("StorageClientTrackDbDto")), get())
    }

    single<SettingsRepository> {
        SettingsRepositoryImpl(get(named("StorageClientBoolean")))
    }

    single<SongsRepository> {
        SongsRepositoryImpl(get(), get(), get(), get())
    }

    factory { TrackDbConvertor() }

    single<FavoriteRepository> {
        FavoriteRepositoryImpl(get(), get())
    }
}