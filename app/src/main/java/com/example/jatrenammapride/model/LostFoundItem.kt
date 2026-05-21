package com.example.jatrenammapride.model

data class LostFoundItem(
    val id: String = "",
    val title: String = "",
    val description: String = "",
    val imageUrl: String = "",
    val contact: String = "",
    val date: String = "",
    val resolved: Boolean = false,
    val type: String = "Lost"  // "Lost" or "Found"
)