package com.example.happypawspets.data.model

import androidx.compose.ui.graphics.vector.ImageVector
import com.google.gson.annotations.SerializedName

data class Product(
    val id: Int,
    val name: String,
    val price: String,
    @SerializedName("imageUrl")
    val imageUrl: String,
    val description: String = ""
)

data class Category(
    val name: String,
    val icon: ImageVector
)
