package com.example.medawalatraders.model

data class CreditTransaction(
    val id: Int,
    val date: String,
    val description: String,
    val referenceId: String,
    val type: String,
    val amount: Double,
    val runningBalance: Double
)

data class CreditSummary(
    val totalCreditLimit: Double,
    val outstandingBalance: Double,
    val availableCredit: Double,
    val dueDate: String,
    val status: String,
    val transactions: List<CreditTransaction>
)
