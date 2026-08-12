package com.niru.gymconcierge.data.db

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

enum class ItemStatus { PENDING, COMPLETED, SKIPPED }

@Entity(tableName = "sessions")
data class SessionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val dayIndex: Int,
    val dayLabel: String,
    val startedAt: Long,
    val endedAt: Long? = null,
    val plannedCount: Int,
    val completedCount: Int = 0,
    val skippedCount: Int = 0,
    /** Sum of rest timer runs, milliseconds. */
    val totalRestMs: Long = 0
) {
    val durationMs: Long get() = (endedAt ?: startedAt) - startedAt
    val completionRate: Float get() = if (plannedCount == 0) 0f else completedCount.toFloat() / plannedCount
}

@Entity(
    tableName = "exercise_logs",
    foreignKeys = [ForeignKey(
        entity = SessionEntity::class,
        parentColumns = ["id"],
        childColumns = ["sessionId"],
        onDelete = ForeignKey.CASCADE
    )],
    indices = [Index("sessionId")]
)
data class ExerciseLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val sessionId: Long,
    val exerciseId: String,
    val name: String,
    val orderIndex: Int,
    val status: ItemStatus,
    val resolvedAt: Long?,
    val restMs: Long
)
