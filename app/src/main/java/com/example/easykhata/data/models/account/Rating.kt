package com.example.easykhata.data.models.account
data class Rating(
    val userId: String = "",
    val rating: Int = 0,
    val feedback: String = "",
    val createdAt: Long = System.currentTimeMillis()
)