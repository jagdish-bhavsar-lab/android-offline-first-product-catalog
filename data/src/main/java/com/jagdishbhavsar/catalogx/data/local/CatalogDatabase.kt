package com.jagdishbhavsar.catalogx.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(
    entities = [
        ProductEntity::class,
        RemoteKeysEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class CatalogDatabase : RoomDatabase() {

    abstract fun productDao(): ProductDao
    abstract fun remoteKeysDao(): RemoteKeysDao
}