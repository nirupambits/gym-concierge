package com.niru.gymconcierge.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface SessionDao {

    @Insert
    suspend fun insertSession(s: SessionEntity): Long

    @Update
    suspend fun updateSession(s: SessionEntity)

    @Insert
    suspend fun insertLogs(logs: List<ExerciseLogEntity>)

    @Query("SELECT * FROM sessions WHERE id = :id")
    suspend fun session(id: Long): SessionEntity?

    @Query("SELECT * FROM sessions WHERE endedAt IS NOT NULL ORDER BY startedAt DESC")
    fun history(): Flow<List<SessionEntity>>

    @Query("SELECT * FROM sessions WHERE endedAt IS NOT NULL ORDER BY startedAt DESC LIMIT 1")
    fun lastCompleted(): Flow<SessionEntity?>

    @Query("SELECT * FROM exercise_logs WHERE sessionId = :sessionId ORDER BY orderIndex")
    suspend fun logs(sessionId: Long): List<ExerciseLogEntity>

    @Query("SELECT startedAt FROM sessions WHERE endedAt IS NOT NULL ORDER BY startedAt DESC LIMIT 120")
    fun recentStarts(): Flow<List<Long>>
}
