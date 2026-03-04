package com.jagdishbhavsar.catalogx.data.mapper

import com.jagdishbhavsar.catalogx.data.local.ProductEntity
import com.jagdishbhavsar.catalogx.data.remote.ProductDto
import com.jagdishbhavsar.catalogx.domain.model.Product

fun ProductDto.toEntity(): ProductEntity {
    return ProductEntity(
        id = id,
        title = title,
        description = description,
        price = price,
        thumbnail = thumbnail,
        category = category
    )
}

fun ProductEntity.toDomain(): Product {
    return Product(
        id = id,
        title = title,
        description = description,
        price = price,
        thumbnail = thumbnail,
        category = category
    )
}