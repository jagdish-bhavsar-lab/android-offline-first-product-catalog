package com.jagdishbhavsar.catalogx.di

import android.content.Context
import androidx.room.Room
import com.jagdishbhavsar.catalogx.data.local.CatalogDatabase
import com.jagdishbhavsar.catalogx.data.remote.ProductApi
import com.jagdishbhavsar.catalogx.data.repository.ProductRepositoryImpl
import com.jagdishbhavsar.catalogx.domain.repository.ProductRepository
import com.jagdishbhavsar.catalogx.domain.usecase.GetProductsUseCase
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

class AppContainer(context: Context) {

    private val moshi = Moshi.Builder()
        .add(KotlinJsonAdapterFactory())
        .build()

    private val retrofit = Retrofit.Builder()
        .baseUrl("https://dummyjson.com/")
        .addConverterFactory(MoshiConverterFactory.create(moshi))
        .build()

    private val api = retrofit.create(ProductApi::class.java)

    private val database = Room.databaseBuilder(
        context,
        CatalogDatabase::class.java,
        "catalog_database"
    ).build()

    val repository: ProductRepository =
        ProductRepositoryImpl(api, database)

    val getProductsUseCase = GetProductsUseCase(repository)
}