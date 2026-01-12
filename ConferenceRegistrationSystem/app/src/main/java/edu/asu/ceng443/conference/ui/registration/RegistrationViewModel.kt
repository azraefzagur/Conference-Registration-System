package edu.asu.ceng443.conference.ui.registration

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import edu.asu.ceng443.conference.ConferenceApplication
import edu.asu.ceng443.conference.data.ParticipantEntity
import kotlinx.coroutines.launch
import android.database.sqlite.SQLiteConstraintException

data class RegistrationUiState(
    val message: String,
    val isError: Boolean = false
)

class RegistrationViewModel(application: Application) : AndroidViewModel(application) {

    private val repo = (application as ConferenceApplication).repository

    private val _photoPath = MutableLiveData<String?>(null)
    val photoPath: LiveData<String?> = _photoPath

    private val _uiState = MutableLiveData(RegistrationUiState(message = ""))
    val uiState: LiveData<RegistrationUiState> = _uiState

    fun setPhotoPath(path: String?) {
        _photoPath.value = path
    }

    fun register(
        userId: Int,
        fullName: String,
        title: String,
        registrationType: Int
    ) {
        val photo = _photoPath.value
        if (photo.isNullOrBlank()) {
            _uiState.postValue(RegistrationUiState(message = "PHOTO_REQUIRED", isError = true))
            return
        }

        val participant = ParticipantEntity(
            userId = userId,
            fullName = fullName,
            title = title,
            registrationType = registrationType,
            photoPath = photo
        )

        viewModelScope.launch {
            try {
                repo.registerParticipant(participant)
                _uiState.postValue(RegistrationUiState(message = "Registered successfully.", isError = false))
            } catch (e: SQLiteConstraintException) {
                _uiState.postValue(RegistrationUiState(message = "DUPLICATE_ID", isError = true))
            } catch (e: Exception) {
                _uiState.postValue(RegistrationUiState(message = "Registration failed: ${e.message}", isError = true))
            }
        }
    }

    fun clearStatus() {
        _uiState.value = RegistrationUiState(message = "")
    }
}
