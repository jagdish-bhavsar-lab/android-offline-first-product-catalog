package com.jagdishbhavsar.catalogx.domain.usecase

import com.jagdishbhavsar.catalogx.domain.repository.ProductRepository

class GetProductsUseCase(
    private val repository: ProductRepository
) {
    operator fun invoke(query: String?, category: String?) = repository.getProducts(query, category)
}