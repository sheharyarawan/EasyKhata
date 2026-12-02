package com.example.easykhata.ui.viewModels.account
import androidx.lifecycle.ViewModel
import com.example.easykhata.data.models.UiState
import com.example.easykhata.data.models.account.Rating
import com.example.easykhata.data.repositories.RatingRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
@HiltViewModel
class RatingViewModel @Inject constructor(
    private val ratingRepository: RatingRepository
) : ViewModel() {
    private val _submitRatingState =
        MutableStateFlow<UiState<Unit>>(UiState.Idle)
    val submitRatingState = _submitRatingState.asStateFlow()
    fun submitRating(rating: Int, feedback: String) {
        _submitRatingState.value = UiState.Loading
        val userRating = Rating(
            rating = rating,
            feedback = feedback
        )
        ratingRepository.submitRating(
            rating = userRating,
            onSuccess = {
                _submitRatingState.value = UiState.Success(Unit)
            },
            onFailure = { exception ->
                _submitRatingState.value =
                    UiState.Error(exception.message ?: "Failed to submit rating")
            }
        )
    }
    fun resetSubmitRatingState() {
        _submitRatingState.value = UiState.Idle
    }
}