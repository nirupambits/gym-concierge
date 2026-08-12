package com.niru.gymconcierge

import android.app.Application
import com.niru.gymconcierge.data.db.AppDatabase
import com.niru.gymconcierge.data.repo.SessionRepository

/** No DI framework: one database, one repository, constructed once. */
class GymApp : Application() {
    val repository: SessionRepository by lazy {
        SessionRepository(AppDatabase.get(this).sessionDao())
    }
}
