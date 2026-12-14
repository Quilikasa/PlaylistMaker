package ru.quilikasa.playlistmaker.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "track_favorites")
data class TrackEntity (
    @PrimaryKey
    val trackId: Long,
    val artworkUrl100: String,
    val artworkUrl500: String,
    val trackName: String,
    val artistName: String,
    val collectionName: String,
    val releaseYear: String,
    val primaryGenreName: String,
    val country: String,
    val trackTimeMillis: Long,
    val previewUrl: String,
    val viewDate: Long,
    var isFavorite: Boolean = false,
)