package com.example.easykhata.data.repositories
import com.example.easykhata.data.models.account.Rating
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import javax.inject.Inject
class RatingRepositoryImpl@Inject constructor(
    private val firebaseAuth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : RatingRepository {
    override fun submitRating(
        rating: Rating,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    ) {
        val userId = firebaseAuth.currentUser?.uid
        if (userId.isNullOrBlank()) {
            onFailure(Exception("User is not logged in"))
            return
        }
        val userRating = rating.copy(userId = userId)
        firestore.collection("appRatings")
            .document(userId)
            .set(userRating)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { exception ->
                onFailure(exception)
            }
    }
}