
package com.example.medawalatraders.network

import com.example.medawalatraders.model.Product
import com.google.gson.annotations.SerializedName
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

// Registration request
data class RegisterRequest(
    @SerializedName("full_name")
    val fullName: String,
    val email: String,
    val phone: String,
    val password: String
)

// Login request
data class LoginRequest(
    val email: String,
    val password: String
)

// Basic API response
data class BasicResponse(
    val success: Boolean,
    val message: String
)

// Customer details returned after login
data class UserData(
    val id: Int,

    @SerializedName("full_name")
    val fullName: String,

    val email: String,
    val phone: String,
    val role: String,
    val status: String
)

// Login API response
data class LoginResponse(
    val success: Boolean,
    val message: String,
    val user: UserData?
)

// Complete products API response
data class ProductResponse(
    val success: Boolean,

    @SerializedName("total_products")
    val totalProducts: Int,

    val products: List<Product>
)

// API endpoints
interface ApiService {

    @POST("register.php")
    fun register(
        @Body request: RegisterRequest
    ): Call<BasicResponse>

    @POST("login.php")
    fun login(
        @Body request: LoginRequest
    ): Call<LoginResponse>

    @GET("get_products.php")
    fun getProducts(): Call<ProductResponse>
}
