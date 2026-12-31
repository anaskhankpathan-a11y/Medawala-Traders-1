package com.example.medawalatraders.model

data class OrderStatusStep(
    val title: String,
    val description: String,
    val timestamp: String,
    val isCompleted: Boolean,
    val isCurrent: Boolean
)

data class OrderItem(
    val productName: String,
    val quantity: Int,
    val unitPrice: Double,
    val totalAmount: Double
)

data class Order(
    val orderId: String,
    val orderDate: String,
    val totalAmount: Double,
    val paymentMode: String,
    val deliveryAddress: String,
    val status: String,
    val estimatedDelivery: String,
    val items: List<OrderItem>,
    val trackingSteps: List<OrderStatusStep>
)
