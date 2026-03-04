package com.jagdishbhavsar.catalogx.data.repository

import androidx.paging.*
import androidx.room.withTransaction
import com.jagdishbhavsar.catalogx.data.local.CatalogDatabase
import com.jagdishbhavsar.catalogx.data.local.ProductEntity
import com.jagdishbhavsar.catalogx.data.local.RemoteKeysEntity
import com.jagdishbhavsar.catalogx.data.mapper.toEntity
import com.jagdishbhavsar.catalogx.data.remote.ProductApi
import retrofit2.HttpException
import java.io.IOException

@OptIn(ExperimentalPagingApi::class)
class ProductRemoteMediator(
    private val query: String?,
    private val api: ProductApi,
    private val database: CatalogDatabase
) : RemoteMediator<Int, ProductEntity>() {

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, ProductEntity>
    ): MediatorResult {

        val page = when (loadType) {

            LoadType.REFRESH -> {
                0
            }

            LoadType.PREPEND -> {
                return MediatorResult.Success(endOfPaginationReached = true)
            }

            LoadType.APPEND -> {
                val lastItem = state.lastItemOrNull()
                if (lastItem == null) {
                    0
                } else {
                    state.pages.size * state.config.pageSize
                }
            }
        }

        try {
            val response = api.getProducts(
                limit = state.config.pageSize,
                skip = page,
                query = query
            )

            val endOfPaginationReached =
                response.products.isEmpty()

            database.withTransaction {

                if (loadType == LoadType.REFRESH) {
                    database.remoteKeysDao().clearRemoteKeys()
                    database.productDao().clearAll()
                }

                val entities = response.products.map { it.toEntity() }

                database.productDao().insertAll(entities)

                val keys = entities.map {
                    RemoteKeysEntity(
                        productId = it.id,
                        prevKey = null,
                        nextKey = if (endOfPaginationReached) null else page + state.config.pageSize
                    )
                }

                database.remoteKeysDao().insertAll(keys)
            }

            return MediatorResult.Success(endOfPaginationReached)

        } catch (e: IOException) {
            return MediatorResult.Error(e)
        } catch (e: HttpException) {
            return MediatorResult.Error(e)
        }
    }
}