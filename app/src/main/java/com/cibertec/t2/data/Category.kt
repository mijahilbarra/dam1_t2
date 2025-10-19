package com.cibertec.t2.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Data class representing an expense category with icon, limit, and color
 */
data class Category(
    val id: Int,
    val name: String,
    val monthlyLimit: Double,
    val icon: ImageVector,
    val color: Color
) {
    companion object {
        // Predefined categories with their properties
        val ALIMENTACION = Category(
            id = 1,
            name = "Alimentación",
            monthlyLimit = 800.0,
            icon = Icons.Default.ShoppingCart,
            color = Color(0xFF4CAF50)
        )
        
        val TRANSPORTE = Category(
            id = 2,
            name = "Transporte",
            monthlyLimit = 300.0,
            icon = Icons.Default.DirectionsCar,
            color = Color(0xFF2196F3)
        )
        
        val ENTRETENIMIENTO = Category(
            id = 3,
            name = "Entretenimiento",
            monthlyLimit = 200.0,
            icon = Icons.Default.Movie,
            color = Color(0xFF9C27B0)
        )
        
        val VIVIENDA = Category(
            id = 4,
            name = "Vivienda",
            monthlyLimit = 1500.0,
            icon = Icons.Default.Home,
            color = Color(0xFFFF9800)
        )
        
        val SALUD = Category(
            id = 5,
            name = "Salud",
            monthlyLimit = 400.0,
            icon = Icons.Default.MedicalServices,
            color = Color(0xFFF44336)
        )
        
        val CAFE_BEBIDAS = Category(
            id = 6,
            name = "Café/Bebidas",
            monthlyLimit = 150.0,
            icon = Icons.Default.Restaurant,
            color = Color(0xFF795548)
        )
        
        val COMPRAS = Category(
            id = 7,
            name = "Compras",
            monthlyLimit = 500.0,
            icon = Icons.Default.LocalMall,
            color = Color(0xFFE91E63)
        )
        
        val OTROS = Category(
            id = 8,
            name = "Otros",
            monthlyLimit = 300.0,
            icon = Icons.Default.Category,
            color = Color(0xFF607D8B)
        )
        
        // List of all predefined categories
        fun getAllCategories(): List<Category> {
            return listOf(
                ALIMENTACION,
                TRANSPORTE,
                ENTRETENIMIENTO,
                VIVIENDA,
                SALUD,
                CAFE_BEBIDAS,
                COMPRAS,
                OTROS
            )
        }
        
        // Get category by ID
        fun getCategoryById(id: Int): Category? {
            return getAllCategories().find { it.id == id }
        }
        
        // Get category by name
        fun getCategoryByName(name: String): Category? {
            return getAllCategories().find { it.name == name }
        }
    }
}

