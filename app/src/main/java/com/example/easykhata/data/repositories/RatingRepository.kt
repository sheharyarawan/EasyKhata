package com.example.easykhata.data.repositories
import com.example.easykhata.data.models.account.Rating
interface RatingRepository {
    fun submitRating(
        rating: Rating,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    )
}