package ru.quilikasa.playlistmaker.db

import androidx.room.Database
import androidx.room.RoomDatabase
import ru.quilikasa.playlistmaker.db.dao.TracksDao
import ru.quilikasa.playlistmaker.db.entity.TrackEntity

@Database(version = 1, entities = [TrackEntity::class])
abstract class AppDatabase : RoomDatabase() {
    abstract fun tracksDao(): TracksDao
}