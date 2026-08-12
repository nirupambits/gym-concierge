package com.niru.gymconcierge.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import com.niru.gymconcierge.data.plan.Plan
import com.niru.gymconcierge.data.plan.TrainingDay
import com.niru.gymconcierge.pictogram.PictogramView
import com.niru.gymconcierge.ui.theme.Mark
import com.niru.gymconcierge.ui.theme.Surface1
import com.niru.gymconcierge.ui.theme.Surface2
import java.time.LocalDate

/**
 * Landing screen. Resolves the local weekday to today's routine, or shows the
 * recovery state with a manual override when today is not a training day.
 */
@Composable
fun TodayScreen(
    today: LocalDate,
    onStart: (TrainingDay) -> Unit,
    onOpenHistory: () -> Unit
) {
    val scheduled = Plan.forDayOfWeek(today.dayOfWeek)
    val scroll = rememberScrollState()

    Column(
        Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(scroll)
            .padding(20.dp)
    ) {
        Spacer(Modifier.height(28.dp))
        Eyebrow(Plan.BLOCK_NAME)
        Spacer(Modifier.height(4.dp))
        Text(
            today.dayOfWeek.name.lowercase().replaceFirstChar { it.uppercase() },
            style = MaterialTheme.typography.displaySmall,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(Modifier.height(20.dp))

        if (scheduled != null) {
            TodayCard(scheduled, onStart)
        } else {
            RestCard()
        }

        Spacer(Modifier.height(24.dp))
        Eyebrow("Start another day")
        Spacer(Modifier.height(8.dp))

        Plan.days.filter { it != scheduled }.forEach { day ->
            OtherDayRow(day) { onStart(day) }
            Spacer(Modifier.height(8.dp))
        }

        Spacer(Modifier.height(20.dp))
        OutlinedButton(onClick = onOpenHistory, modifier = Modifier.fillMaxWidth()) {
            Text("History and streak")
        }
        Spacer(Modifier.height(40.dp))
    }
}

@Composable
private fun TodayCard(day: TrainingDay, onStart: (TrainingDay) -> Unit) {
    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(4.dp))
            .background(Surface1)
            .padding(18.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            SolidChip("Today")
            Spacer(Modifier.width(8.dp))
            Eyebrow("${day.emphasis} emphasis")
        }
        Spacer(Modifier.height(10.dp))
        Text(day.label, style = MaterialTheme.typography.displaySmall, color = MaterialTheme.colorScheme.onSurface)
        Spacer(Modifier.height(6.dp))
        Text(
            "${day.exercises.size} exercises  /  ${day.totalSets} working sets  /  ~${day.estimatedMinutes} min",
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(14.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                Modifier
                    .size(72.dp)
                    .clip(RoundedCornerShape(3.dp))
                    .background(Surface2)
                    .padding(6.dp)
            ) {
                PictogramView(day.exercises.first().pictogram, Modifier.fillMaxSize())
            }
            Spacer(Modifier.width(12.dp))
            Column {
                Eyebrow("Anchor lift")
                Text(
                    day.anchor,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
        Spacer(Modifier.height(18.dp))
        Button(
            onClick = { onStart(day) },
            modifier = Modifier.fillMaxWidth().height(52.dp),
            shape = RoundedCornerShape(3.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Mark)
        ) {
            Text("Start workout", style = MaterialTheme.typography.titleMedium)
        }
    }
}

@Composable
private fun RestCard() {
    Column(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(4.dp))
            .background(Surface1)
            .padding(18.dp)
    ) {
        Eyebrow("Recovery day")
        Spacer(Modifier.height(8.dp))
        Text(
            "No session scheduled",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onSurface
        )
        Spacer(Modifier.height(6.dp))
        Text(
            "The block runs Mon, Tue, Thu, Fri. Walking counts today - the 10k step floor is what " +
                "holds the lower body without eating into upper recovery.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun OtherDayRow(day: TrainingDay, onClick: () -> Unit) {
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(3.dp))
            .background(Surface1)
            .clickable(onClick = onClick)
            .padding(14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(day.label, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
            Spacer(Modifier.height(2.dp))
            Eyebrow("${day.dayOfWeek.name.take(3)}  /  ${day.totalSets} sets  /  ${day.anchor}")
        }
        Text("Start", style = MaterialTheme.typography.labelSmall, color = Mark)
    }
}
