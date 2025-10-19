package com.cibertec.t2.data

/**
 * Data class representing an expense entry
 */
data class Expense(
    val id: Long = 0,
    val amount: Double,
    val description: String,
    val date: String, // Format: dd/MM/yyyy
    val categoryId: Int,
    val timestamp: Long = System.currentTimeMillis() // For sorting by most recent
)

