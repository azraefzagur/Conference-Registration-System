package edu.asu.ceng443.conference

import android.app.Application
import edu.asu.ceng443.conference.data.AppDatabase
import edu.asu.ceng443.conference.data.ParticipantRepository

class ConferenceApplication : Application() {
    val database: AppDatabase by lazy { AppDatabase.getInstance(this) }
    val repository: ParticipantRepository by lazy { ParticipantRepository(database.participantDao()) }
}
