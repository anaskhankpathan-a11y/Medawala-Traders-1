package com.example.medawalatraders.model

data class Address(
    val id: Int,
    val title: String,
    val fullName: String,
    val phone: String,
    val streetAddress: String,
    val city: String,
    val state: String,
    val pincode: String,
    val isDefault: Boolean = false
)
