package ru.quilikasa.playlistmaker.data.converters

import ru.quilikasa.playlistmaker.data.db.entity.TrackEntity
import ru.quilikasa.playlistmaker.domain.models.Track

class TrackDbConvertor {

    fun mapToEntity(track: Track): TrackEntity {
        return TrackEntity(track.trackId, track.artworkUrl100, track.artworkUrl500, track.trackName,
            track.artistName, track.collectionName, track.releaseYear, track.primaryGenreName,
            track.country, track.trackTimeMillis, track.previewUrl, track.viewDate, track.isFavorite)
    }

    fun mapToDomain(trackEntity: TrackEntity): Track {
        return Track(trackEntity.trackName, trackEntity.artistName, trackEntity.trackTimeMillis,
            trackEntity.artworkUrl100, trackEntity.artworkUrl500, trackEntity.trackId,
            trackEntity.collectionName, "", trackEntity.releaseYear, trackEntity.primaryGenreName,
            trackEntity.country, trackEntity.previewUrl, trackEntity.viewDate, trackEntity.isFavorite)
    }
}