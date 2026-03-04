package com.jagdishbhavsar.catalogx.data.remote


data class ProductDto(
    val id: Int,
    val title: String,
    val description: String,
    val price: Double,
    val thumbnail: String,
    val category: String
)
