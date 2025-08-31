package com.example.shoppinglist.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.shoppinglist.data.local.entity.ShoppingItemEntity
import com.example.shoppinglist.data.local.entity.ShoppingListEntity

@Database(
    entities = [ShoppingListEntity::class, ShoppingItemEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun shoppingDao(): ShoppingDao
}
