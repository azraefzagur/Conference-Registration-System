package edu.asu.ceng443.conference.data

class ParticipantRepository(
    private val dao: ParticipantDao
) {
    suspend fun registerParticipant(participant: ParticipantEntity) {
        dao.insert(participant)
    }

    suspend fun findById(userId: Int): ParticipantEntity? {
        return dao.getById(userId)
    }
}
