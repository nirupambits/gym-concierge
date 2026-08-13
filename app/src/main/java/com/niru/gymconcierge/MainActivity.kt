package com.niru.gymconcierge

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.niru.gymconcierge.ui.screens.HistoryScreen
import com.niru.gymconcierge.ui.screens.SessionScreen
import com.niru.gymconcierge.ui.screens.SummaryScreen
import com.niru.gymconcierge.ui.screens.TodayScreen
import com.niru.gymconcierge.ui.theme.GymConciergeTheme
import com.niru.gymconcierge.ui.vm.SessionViewModel
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

private enum class Route { TODAY, SESSION, SUMMARY, HISTORY }

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GymConciergeTheme {
                val app = LocalContext.current.applicationContext as GymApp
                val vm: SessionViewModel = viewModel(
                    factory = SessionViewModel.Factory(app.repository)
                )
                val state by vm.state.collectAsStateWithLifecycle()
                val sessions by vm.history.collectAsStateWithLifecycle(initialValue = emptyList())
                val starts by vm.recentStarts.collectAsStateWithLifecycle(initialValue = emptyList())

                var route by rememberSaveable { mutableStateOf(Route.TODAY) }
                val zone = remember { ZoneId.systemDefault() }

                when (route) {
                    Route.TODAY -> TodayScreen(
                        today = LocalDate.now(zone),
                        onStart = { day -> vm.start(day); route = Route.SESSION },
                        onOpenHistory = { route = Route.HISTORY }
                    )

                    Route.SESSION -> SessionScreen(
                        vm = vm,
                        state = state,
                        onFinished = { route = Route.SUMMARY }
                    )

                    Route.SUMMARY -> SummaryScreen(state) {
                        vm.reset()
                        route = Route.TODAY
                    }

                    Route.HISTORY -> HistoryScreen(
                        sessions = sessions,
                        completedDays = starts
                            .map { Instant.ofEpochMilli(it).atZone(zone).toLocalDate() }
                            .toSet(),
                        onBack = { route = Route.TODAY }
                    )
                }
            }
        }
    }
}
