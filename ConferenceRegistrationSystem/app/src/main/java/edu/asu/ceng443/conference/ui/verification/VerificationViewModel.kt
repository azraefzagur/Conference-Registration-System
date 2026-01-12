package edu.asu.ceng443.conference.ui.verification

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import edu.asu.ceng443.conference.ConferenceApplication
import edu.asu.ceng443.conference.data.ParticipantEntity
import kotlinx.coroutines.launch

sealed class VerificationUiState {
    data object Idle : VerificationUiState()
    data class NotFound(val message: String) : VerificationUiState()
    data class Found(val participant: ParticipantEntity) : VerificationUiState()
    data class Error(val message: String) : VerificationUiState()
}

class VerificationViewModel(application: Application) : AndroidViewModel(application) {

    private val repo = (application as ConferenceApplication).repository

    private val _state = MutableLiveData<VerificationUiState>(VerificationUiState.Idle)
    val state: LiveData<VerificationUiState> = _state

    fun verify(userId: Int) {
        viewModelScope.launch {
            try {
                val p = repo.findById(userId)
                if (p == null) {
                    _state.postValue(VerificationUiState.NotFound("NOT_FOUND"))
                } else {
                    _state.postValue(VerificationUiState.Found(p))
                }
            } catch (e: Exception) {
                _state.postValue(VerificationUiState.Error(e.message ?: "Unknown error"))
            }
        }
    }

    fun reset() {
        _state.value = VerificationUiState.Idle
    }
}
