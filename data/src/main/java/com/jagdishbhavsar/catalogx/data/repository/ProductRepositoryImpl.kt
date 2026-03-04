package com.jagdishbhavsar.catalogx.data.repository

import androidx.paging.*
import com.jagdishbhavsar.catalogx.data.local.CatalogDatabase
import com.jagdishbhavsar.catalogx.data.local.ProductEntity
import com.jagdishbhavsar.catalogx.data.mapper.toDomain
import com.jagdishbhavsar.catalogx.data.remote.ProductApi
import com.jagdishbhavsar.catalogx.domain.model.Product
import com.jagdishbhavsar.catalogx.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

@OptIn(ExperimentalPagingApi::class)
class ProductRepositoryImpl(
    private val api: ProductApi,
    private val database: CatalogDatabase
) : ProductRepository {

    override fun getProducts(
        query: String?,
        category: String?
    ): Flow<PagingData<Product>> {

        val pagingSourceFactory = {
            database.productDao().pagingSource(query)
        }

        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false
            ),
            remoteMediator = ProductRemoteMediator(
                query = query,
                api = api,
                database = database
            ),
            pagingSourceFactory = pagingSourceFactory
        ).flow.map { pagingData ->
            pagingData.map { entity ->
                entity.toDomain()
            }
        }
    }

    override suspend fun toggleWishlist(productId: Int) {
        database.productDao().toggleWishlist(productId)
    }
}