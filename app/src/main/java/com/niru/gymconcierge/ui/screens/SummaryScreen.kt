package com.niru.gymconcierge.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.niru.gymconcierge.data.db.ItemStatus
import com.niru.gymconcierge.ui.theme.Ghost
import com.niru.gymconcierge.ui.theme.Mark
import com.niru.gymconcierge.ui.theme.Surface1
import com.niru.gymconcierge.ui.vm.SessionState
import com.niru.gymconcierge.util.formatClock
import kotlin.math.roundToInt

@Composable
fun SummaryScreen(state: SessionState, onDone: () -> Unit) {
    val scroll = rememberScrollState()
    val restCount = state.queue.count { it.status == ItemStatus.COMPLETED }.coerceAtLeast(1)
    val avgRest = state.totalRestMs / restCount

    Column(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scroll)
            .padding(20.dp)
    ) {
        Spacer(Modifier.height(28.dp))
        Eyebrow("Session complete")
        Text(
            state.day.label,
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(Modifier.height(20.dp))

        Row {
            Metric("Duration", formatClock(state.durationMs), Modifier.weight(1f))
            Metric(
                "Completion",
                "${((state.completed.toFloat() / state.queue.size.coerceAtLeast(1)) * 100).roundToInt()}%",
                Modifier.weight(1f)
            )
        }
        Spacer(Modifier.height(12.dp))
        Row {
            Metric("Total rest", formatClock(state.totalRestMs), Modifier.weight(1f))
            Metric("Avg rest / set", formatClock(avgRest), Modifier.weight(1f))
        }

        Spacer(Modifier.height(24.dp))
        Eyebrow("Exercise log")
        Spacer(Modifier.height(8.dp))

        state.queue.forEach { item ->
            Row(
                Modifier.fillMaxWidth().padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(
                        item.exercise.name,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Eyebrow("${item.exercise.sets} x ${item.exercise.reps}")
                }
                when (item.status) {
                    ItemStatus.COMPLETED -> Chip("Done", color = Mark)
                    ItemStatus.SKIPPED -> Chip("Skipped", color = Ghost)
                    ItemStatus.PENDING -> Chip("Pending", color = Ghost)
                }
            }
            HorizontalDivider(color = Surface1)
        }

        Spacer(Modifier.height(24.dp))
        Button(
            onClick = onDone,
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(3.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Mark)
        ) { Text("Done") }
        Spacer(Modifier.height(40.dp))
    }
}

@Composable
private fun Metric(label: String, value: String, modifier: Modifier = Modifier) {
    Column(
        modifier
            .padding(end = 8.dp)
            .clip(RoundedCornerShape(3.dp))
            .background(Surface1)
            .padding(14.dp)
    ) {
        Eyebrow(label)
        Spacer(Modifier.height(4.dp))
        Text(value, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onSurface)
    }
}
