package com.niru.gymconcierge.ui.vm

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.niru.gymconcierge.data.db.ExerciseLogEntity
import com.niru.gymconcierge.data.db.ItemStatus
import com.niru.gymconcierge.data.plan.Exercise
import com.niru.gymconcierge.data.plan.Plan
import com.niru.gymconcierge.data.plan.TrainingDay
import com.niru.gymconcierge.data.repo.SessionRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/** One entry in the live queue. */
data class QueueItem(
    val exercise: Exercise,
    val status: ItemStatus = ItemStatus.PENDING,
    val resolvedAt: Long? = null,
    val restMs: Long = 0
)

data class SessionState(
    val day: TrainingDay = Plan.days[0],
    val sessionId: Long = 0,
    val started: Boolean = false,
    val finished: Boolean = false,
    val startedAt: Long = 0,
    val endedAt: Long = 0,
    val queue: List<QueueItem> = emptyList(),
    val cursor: Int = 0,
    val restRemaining: Int = 0,     // seconds
    val restRunning: Boolean = false,
    val totalRestMs: Long = 0,
    val replayTick: Int = 0
) {
    val current: QueueItem? get() = queue.getOrNull(cursor)
    val completed: Int get() = queue.count { it.status == ItemStatus.COMPLETED }
    val skipped: Int get() = queue.count { it.status == ItemStatus.SKIPPED }
    val pending: Int get() = queue.count { it.status == ItemStatus.PENDING }
    val positionLabel: String get() = "${cursor + 1} of ${queue.size}"
    val durationMs: Long get() = (if (finished) endedAt else System.currentTimeMillis()) - startedAt
}

class SessionViewModel(private val repo: SessionRepository) : ViewModel() {

    private val _state = MutableStateFlow(SessionState())
    val state: StateFlow<SessionState> = _state.asStateFlow()

    val history = repo.history()
    val recentStarts = repo.recentStarts()

    private var restJob: Job? = null

    fun start(day: TrainingDay) {
        val now = System.currentTimeMillis()
        _state.value = SessionState(
            day = day,
            started = true,
            startedAt = now,
            queue = day.exercises.map { QueueItem(it) }
        )
        viewModelScope.launch {
            val id = repo.open(day.index, day.label, day.exercises.size, now)
            _state.update { it.copy(sessionId = id) }
        }
    }

    /** Mark done, log the timestamp, advance, and arm the rest timer. */
    fun checkOffAndNext() {
        val s = _state.value
        val item = s.current ?: return
        val q = s.queue.toMutableList()
        q[s.cursor] = item.copy(status = ItemStatus.COMPLETED, resolvedAt = System.currentTimeMillis())
        _state.value = s.copy(queue = q, replayTick = s.replayTick + 1)
        advance()
        startRest(item.exercise.restSeconds)
    }

    /**
     * Skip rule from the spec: pull the item off the top of the queue and append
     * it to the end, flagged skipped until it comes back around.
     */
    fun skipForNow() {
        val s = _state.value
        val item = s.current ?: return
        val q = s.queue.toMutableList()
        q.removeAt(s.cursor)
        q.add(item.copy(status = ItemStatus.SKIPPED))
        val cursor = s.cursor.coerceAtMost(q.lastIndex.coerceAtLeast(0))
        _state.value = s.copy(queue = q, cursor = cursor, replayTick = s.replayTick + 1)
        cancelRest()
    }

    fun previous() {
        val s = _state.value
        if (s.cursor <= 0) return
        _state.value = s.copy(cursor = s.cursor - 1, replayTick = s.replayTick + 1)
        cancelRest()
    }

    fun jumpTo(index: Int) {
        val s = _state.value
        if (index !in s.queue.indices) return
        _state.value = s.copy(cursor = index, replayTick = s.replayTick + 1)
        cancelRest()
    }

    fun replayPictogram() = _state.update { it.copy(replayTick = it.replayTick + 1) }

    private fun advance() {
        val s = _state.value
        val next = (s.cursor + 1).coerceAtMost(s.queue.size - 1)
        _state.update { it.copy(cursor = next, replayTick = it.replayTick + 1) }
    }

    fun startRest(seconds: Int) {
        cancelRest()
        if (seconds <= 0) return
        _state.update { it.copy(restRemaining = seconds, restRunning = true) }
        restJob = viewModelScope.launch {
            var left = seconds
            while (left > 0) {
                delay(1000)
                left--
                _state.update { it.copy(restRemaining = left, totalRestMs = it.totalRestMs + 1000) }
            }
            _state.update { it.copy(restRunning = false) }
        }
    }

    fun cancelRest() {
        restJob?.cancel()
        restJob = null
        _state.update { it.copy(restRunning = false, restRemaining = 0) }
    }

    fun addRest(seconds: Int) {
        val s = _state.value
        if (!s.restRunning) return
        _state.update { it.copy(restRemaining = (it.restRemaining + seconds).coerceAtLeast(0)) }
    }

    /** [markRemainingSkipped] false ends the session leaving items pending. */
    fun finish(markRemainingSkipped: Boolean) {
        cancelRest()
        val s = _state.value
        val q = if (markRemainingSkipped) {
            s.queue.map { if (it.status == ItemStatus.PENDING) it.copy(status = ItemStatus.SKIPPED) else it }
        } else s.queue
        val now = System.currentTimeMillis()
        val finished = s.copy(queue = q, finished = true, endedAt = now)
        _state.value = finished

        viewModelScope.launch {
            repo.close(
                sessionId = finished.sessionId,
                endedAt = now,
                completed = finished.completed,
                skipped = finished.skipped,
                totalRestMs = finished.totalRestMs,
                logs = finished.queue.mapIndexed { i, item ->
                    ExerciseLogEntity(
                        sessionId = finished.sessionId,
                        exerciseId = item.exercise.id,
                        name = item.exercise.name,
                        orderIndex = i,
                        status = item.status,
                        resolvedAt = item.resolvedAt,
                        restMs = item.restMs
                    )
                }
            )
        }
    }

    fun reset() {
        cancelRest()
        _state.value = SessionState()
    }

    class Factory(private val repo: SessionRepository) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T =
            SessionViewModel(repo) as T
    }
}
