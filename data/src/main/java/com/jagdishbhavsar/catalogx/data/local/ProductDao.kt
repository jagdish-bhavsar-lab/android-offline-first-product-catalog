package com.jagdishbhavsar.catalogx.data.local

import androidx.paging.PagingSource
import androidx.room.*

@Dao
interface ProductDao {

    @Query("""
        SELECT * FROM products
        WHERE (:query IS NULL OR title LIKE '%' || :query || '%')
        ORDER BY id ASC
    """)
    fun pagingSource(query: String?): PagingSource<Int, ProductEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(products: List<ProductEntity>)

    @Query("DELETE FROM products")
    suspend fun clearAll()

    @Query("UPDATE products SET isWishlisted = NOT isWishlisted WHERE id = :productId")
    suspend fun toggleWishlist(productId: Int)
}