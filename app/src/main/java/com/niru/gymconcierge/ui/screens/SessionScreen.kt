package com.niru.gymconcierge.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import android.content.Intent
import android.net.Uri
import com.niru.gymconcierge.data.db.ItemStatus
import com.niru.gymconcierge.pictogram.PictogramView
import com.niru.gymconcierge.ui.theme.Ghost
import com.niru.gymconcierge.ui.theme.Mark
import com.niru.gymconcierge.ui.theme.Surface1
import com.niru.gymconcierge.ui.theme.Surface2
import com.niru.gymconcierge.ui.vm.SessionState
import com.niru.gymconcierge.ui.vm.SessionViewModel
import com.niru.gymconcierge.util.formatMmSs
import com.niru.gymconcierge.util.qrBitmap

/**
 * The single-exercise focus screen: one movement at a time, with the queue one
 * swipe away and the finish action always reachable.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SessionScreen(vm: SessionViewModel, state: SessionState, onFinished: () -> Unit) {
    var showQueue by remember { mutableStateOf(false) }
    var showFinish by remember { mutableStateOf(false) }
    val item = state.current

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = { BottomActions(vm, onSkip = { vm.skipForNow() }) }
    ) { pad ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(pad)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(Modifier.height(16.dp))

            // Header: where we are in the queue, and the way out.
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Eyebrow("${state.day.label}  /  Exercise ${state.positionLabel}")
                    Spacer(Modifier.height(2.dp))
                    Eyebrow(
                        "${state.completed} done  /  ${state.skipped} skipped  /  ${state.pending} left",
                        color = Ghost
                    )
                }
                TextButton(onClick = { showFinish = true }) {
                    Text("Finish", color = Mark, style = MaterialTheme.typography.labelSmall)
                }
            }

            Spacer(Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = {
                    if (state.queue.isEmpty()) 0f
                    else (state.completed + state.skipped).toFloat() / state.queue.size
                },
                modifier = Modifier.fillMaxWidth(),
                color = Mark,
                trackColor = Surface2
            )

            if (item == null) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Queue is empty", color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                return@Column
            }

            Spacer(Modifier.height(18.dp))
            Text(
                item.exercise.name,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground
            )
            Spacer(Modifier.height(4.dp))
            Eyebrow(item.exercise.muscle)
            item.exercise.note?.let {
                Spacer(Modifier.height(8.dp))
                Chip(it)
            }

            Spacer(Modifier.height(14.dp))

            // Pictogram plate with replay control.
            Box(
                Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(4.dp))
                    .background(Surface2)
            ) {
                PictogramView(
                    key = item.exercise.pictogram,
                    modifier = Modifier.fillMaxSize().padding(20.dp),
                    replayKey = state.replayTick
                )
                Row(
                    Modifier.align(Alignment.TopStart).padding(10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Eyebrow("Dashed = start", color = Ghost)
                }
                IconButton(
                    onClick = { vm.replayPictogram() },
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(10.dp)
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(Surface1)
                ) {
                    Icon(Icons.Filled.Refresh, contentDescription = "Replay movement", tint = Mark)
                }
            }

            Spacer(Modifier.height(14.dp))
            SetsRow(item.exercise.sets, item.exercise.reps, item.exercise.restSeconds)
            Spacer(Modifier.height(12.dp))
            TutorialRow(item.exercise.tutorialUrl)
            Spacer(Modifier.height(12.dp))

            if (state.restRunning) RestBar(state.restRemaining, vm)

            Spacer(Modifier.height(8.dp))
            TextButton(
                onClick = { showQueue = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Queue  (${state.queue.size})", style = MaterialTheme.typography.labelSmall)
            }
        }
    }

    if (showQueue) {
        ModalBottomSheet(onDismissRequest = { showQueue = false }, containerColor = Surface1) {
            QueueTray(state) { i -> vm.jumpTo(i); showQueue = false }
        }
    }

    if (showFinish) {
        FinishDialog(
            pending = state.pending,
            onDismiss = { showFinish = false },
            onEnd = { markSkipped ->
                showFinish = false
                vm.finish(markSkipped)
                onFinished()
            }
        )
    }
}

@Composable
private fun SetsRow(sets: Int, reps: String, rest: Int) {
    Row(Modifier.fillMaxWidth()) {
        listOf("Sets" to "$sets", "Reps" to reps, "Rest" to formatMmSs(rest)).forEach { (k, v) ->
            Column(Modifier.weight(1f)) {
                Eyebrow(k)
                Text(v, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onBackground)
            }
        }
    }
}

@Composable
private fun TutorialRow(url: String) {
    val ctx = LocalContext.current
    val qr = remember(url) { qrBitmap(url, 200) }
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(3.dp))
            .background(Surface1)
            .clickable { ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url))) }
            .padding(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (qr != null) {
            Image(qr, contentDescription = "Tutorial QR code", modifier = Modifier.size(44.dp))
            Spacer(Modifier.width(10.dp))
        }
        Column {
            Eyebrow("Form check")
            Text(
                "Scan or tap for video tutorials",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun RestBar(remaining: Int, vm: SessionViewModel) {
    Row(
        Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(3.dp))
            .background(Surface1)
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Eyebrow("Resting", color = Mark)
            Text(
                formatMmSs(remaining),
                style = MaterialTheme.typography.displaySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
        TextButton(onClick = { vm.addRest(30) }) { Text("+30s") }
        TextButton(onClick = { vm.cancelRest() }) { Text("Skip rest", color = Mark) }
    }
}

@Composable
private fun BottomActions(vm: SessionViewModel, onSkip: () -> Unit) {
    Column(Modifier.background(MaterialTheme.colorScheme.background).padding(20.dp)) {
        Button(
            onClick = { vm.checkOffAndNext() },
            modifier = Modifier.fillMaxWidth().height(54.dp),
            shape = RoundedCornerShape(3.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Mark)
        ) {
            Text("Check off & next", style = MaterialTheme.typography.titleMedium)
        }
        Spacer(Modifier.height(8.dp))
        Row {
            OutlinedButton(onClick = { vm.previous() }, modifier = Modifier.weight(1f)) { Text("Previous") }
            Spacer(Modifier.width(8.dp))
            OutlinedButton(onClick = onSkip, modifier = Modifier.weight(1f)) { Text("Skip for now") }
        }
    }
}

@Composable
private fun QueueTray(state: SessionState, onJump: (Int) -> Unit) {
    Column(Modifier.padding(horizontal = 20.dp).padding(bottom = 28.dp)) {
        Eyebrow("Session queue")
        Spacer(Modifier.height(10.dp))
        LazyColumn(Modifier.heightIn(max = 420.dp)) {
            itemsIndexed(state.queue) { i, item ->
                val tint = when (item.status) {
                    ItemStatus.COMPLETED -> Mark
                    ItemStatus.SKIPPED -> Ghost
                    ItemStatus.PENDING -> MaterialTheme.colorScheme.onSurface
                }
                Row(
                    Modifier
                        .fillMaxWidth()
                        .clickable { onJump(i) }
                        .padding(vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        Modifier.size(34.dp).clip(RoundedCornerShape(2.dp)).background(Surface2).padding(3.dp)
                    ) { PictogramView(item.exercise.pictogram, Modifier.fillMaxSize(), animate = false) }
                    Spacer(Modifier.width(10.dp))
                    Column(Modifier.weight(1f)) {
                        Text(
                            item.exercise.name,
                            style = MaterialTheme.typography.bodyMedium,
                            color = tint
                        )
                        Eyebrow("${item.exercise.sets} x ${item.exercise.reps}")
                    }
                    if (i == state.cursor) Chip("Now")
                    else Eyebrow(item.status.name.take(4), color = tint)
                }
                HorizontalDivider(color = Surface2)
            }
        }
    }
}

@Composable
private fun FinishDialog(pending: Int, onDismiss: () -> Unit, onEnd: (Boolean) -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = Surface1,
        title = { Text(if (pending > 0) "$pending exercises still pending" else "End session") },
        text = {
            Text(
                if (pending > 0)
                    "Mark the rest as skipped and log the session, or go back and finish the queue."
                else "Log this session and see the summary.",
                textAlign = TextAlign.Start
            )
        },
        confirmButton = {
            TextButton(onClick = { onEnd(true) }) {
                Text(if (pending > 0) "Mark remaining skipped" else "End session", color = Mark)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Back to queue") }
        }
    )
}
