package com.niru.gymconcierge.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.niru.gymconcierge.data.db.SessionEntity
import com.niru.gymconcierge.data.plan.Plan
import com.niru.gymconcierge.ui.theme.Ghost
import com.niru.gymconcierge.ui.theme.Mark
import com.niru.gymconcierge.ui.theme.Surface1
import com.niru.gymconcierge.ui.theme.Surface2
import com.niru.gymconcierge.util.formatClock
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import kotlin.math.roundToInt

/**
 * Consistency view: a 12-week heat map of completed days against the weekly
 * target, plus the raw session log underneath.
 */
@Composable
fun HistoryScreen(
    sessions: List<SessionEntity>,
    completedDays: Set<LocalDate>,
    onBack: () -> Unit
) {
    val zone = ZoneId.systemDefault()
    val fmt = DateTimeFormatter.ofPattern("EEE d MMM")
    val today = LocalDate.now(zone)
    val weeks = 12
    val start = today.minusWeeks((weeks - 1).toLong()).with(java.time.DayOfWeek.MONDAY)
    val thisWeek = completedDays.count { !it.isBefore(today.with(java.time.DayOfWeek.MONDAY)) }

    Column(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        Spacer(Modifier.height(28.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Eyebrow("Consistency")
                Text(
                    "$thisWeek of ${Plan.WEEKLY_TARGET} this week",
                    style = MaterialTheme.typography.displaySmall,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            TextButton(onClick = onBack) { Text("Close", color = Mark) }
        }

        Spacer(Modifier.height(18.dp))

        // Heat map: one column per week, one cell per weekday.
        Row {
            repeat(weeks) { w ->
                Column {
                    repeat(7) { d ->
                        val date = start.plusWeeks(w.toLong()).plusDays(d.toLong())
                        val on = completedDays.contains(date)
                        val isFuture = date.isAfter(today)
                        Box(
                            Modifier
                                .padding(1.dp)
                                .size(13.dp)
                                .clip(RoundedCornerShape(2.dp))
                                .background(
                                    when {
                                        on -> Mark
                                        isFuture -> Surface1
                                        else -> Surface2
                                    }
                                )
                        )
                    }
                }
            }
        }

        Spacer(Modifier.height(22.dp))
        Eyebrow("Logged sessions")
        Spacer(Modifier.height(8.dp))

        if (sessions.isEmpty()) {
            Text(
                "Nothing logged yet. Finish a session and it lands here.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        LazyColumn {
            items(sessions) { s ->
                Row(
                    Modifier.fillMaxWidth().padding(vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            s.dayLabel,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Eyebrow(
                            Instant.ofEpochMilli(s.startedAt).atZone(zone).toLocalDate().format(fmt) +
                                "  /  " + formatClock(s.durationMs) +
                                "  /  rest " + formatClock(s.totalRestMs)
                        )
                    }
                    Text(
                        "${(s.completionRate * 100).roundToInt()}%",
                        style = MaterialTheme.typography.titleMedium,
                        color = if (s.completionRate >= 1f) Mark else Ghost
                    )
                }
                HorizontalDivider(color = Surface1)
            }
        }
    }
}
