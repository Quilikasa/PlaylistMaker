package ru.quilikasa.playlistmaker.data.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import ru.quilikasa.playlistmaker.data.db.entity.TrackEntity

@Dao
interface TracksDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavoriteTrack(track: TrackEntity)

    @Delete
    suspend fun deleteFavoriteTrack(track: TrackEntity)

    @Query("SELECT * FROM track_favorites")
    suspend fun getFavoriteTracks(): List<TrackEntity>

    @Query("SELECT trackId FROM track_favorites")
    suspend fun getFavoriteTrackIds(): List<Long>

    @Query("SELECT * FROM track_favorites WHERE trackId = :id")
    suspend fun getTrackById(id: Long): TrackEntity?
}