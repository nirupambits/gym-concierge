package com.niru.gymconcierge.data.repo

import com.niru.gymconcierge.data.db.ExerciseLogEntity
import com.niru.gymconcierge.data.db.SessionDao
import com.niru.gymconcierge.data.db.SessionEntity
import kotlinx.coroutines.flow.Flow

class SessionRepository(private val dao: SessionDao) {

    fun history(): Flow<List<SessionEntity>> = dao.history()
    fun recentStarts(): Flow<List<Long>> = dao.recentStarts()

    suspend fun open(dayIndex: Int, dayLabel: String, planned: Int, now: Long): Long =
        dao.insertSession(
            SessionEntity(
                dayIndex = dayIndex,
                dayLabel = dayLabel,
                startedAt = now,
                plannedCount = planned
            )
        )

    suspend fun close(
        sessionId: Long,
        endedAt: Long,
        completed: Int,
        skipped: Int,
        totalRestMs: Long,
        logs: List<ExerciseLogEntity>
    ) {
        val s = dao.session(sessionId) ?: return
        dao.updateSession(
            s.copy(
                endedAt = endedAt,
                completedCount = completed,
                skippedCount = skipped,
                totalRestMs = totalRestMs
            )
        )
        dao.insertLogs(logs)
    }
}
