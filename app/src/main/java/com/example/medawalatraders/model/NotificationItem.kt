package com.example.medawalatraders.model

data class NotificationItem(
    val id: Int,
    val title: String,
    val message: String,
    val timestamp: String,
    val type: String,
    var isRead: Boolean = false
)
