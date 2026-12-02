package com.example.easykhata.data.repositories
import com.example.easykhata.data.models.auth.Business
import com.example.easykhata.data.models.auth.User
interface BusinessRepository {
    fun createUserWithBusiness(
        user: User,
        business: Business,
        onSuccess: (String) -> Unit,
        onException: (Exception) -> Unit
    )
    fun getKarobarTypes(): List<String>
    fun getActiveBusinessId(
        onSuccess: (String) -> Unit,
        onFailure: (Exception) -> Unit
    )
    fun createBusiness(
        businessName: String,
        onSuccess: (String) -> Unit,
        onFailure: (Exception) -> Unit
    )
    fun getUserBusinesses(
        onSuccess: (List<Business>) -> Unit,
        onFailure: (Exception) -> Unit
    )
    fun switchBusiness(
        businessId: String,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    )
    fun getActiveBusinessInfo(
        onSuccess: (Business) -> Unit,
        onFailure: (Exception) -> Unit
    )
    fun updateActiveBusinessInfo(
        businessName: String,
        businessType: String,
        businessAddress: String,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    )
    fun deleteBusiness(
        businessId: String,
        onSuccess: () -> Unit,
        onFailure: (Exception) -> Unit
    )
    fun removeActiveBusinessInfoListener()
}