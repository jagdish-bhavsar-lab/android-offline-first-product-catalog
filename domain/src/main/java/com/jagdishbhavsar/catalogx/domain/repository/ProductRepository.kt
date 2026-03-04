package com.jagdishbhavsar.catalogx.domain.repository

import androidx.paging.PagingData
import com.jagdishbhavsar.catalogx.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {

    fun getProducts(
        query: String?,
        category: String?
    ): Flow<PagingData<Product>>

    suspend fun toggleWishlist(productId: Int)
}