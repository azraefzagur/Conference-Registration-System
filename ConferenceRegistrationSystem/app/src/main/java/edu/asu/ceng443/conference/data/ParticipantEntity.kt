package edu.asu.ceng443.conference.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "participants")
data class ParticipantEntity(
    @PrimaryKey val userId: Int,
    val fullName: String,
    val title: String,          // Prof., Dr., Student
    val registrationType: Int,  // 1=Full, 2=Student, 3=None
    val photoPath: String?      // file path (nullable if no photo)
)
