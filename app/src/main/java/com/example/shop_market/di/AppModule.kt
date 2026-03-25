package com.example.shop_market.di

import android.content.Context
import androidx.room.Room
import com.example.shop_market.data.StoreDatabase
import com.example.shop_market.data.preferences.UserPrefs
import com.example.shop_market.data.repository.CategoryRepository
import com.example.shop_market.data.repository.ProductRepository
import com.example.shop_market.data.repository.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): StoreDatabase =
        Room.databaseBuilder(
            context,
            StoreDatabase::class.java,
            "store_db"
        ).fallbackToDestructiveMigration().build()

    @Provides
    @Singleton  // ✅ Добавляем @Singleton
    fun provideUserRepository(db: StoreDatabase): UserRepository =
        UserRepository(db.userDao())

    @Provides
    @Singleton  // ✅ Добавляем @Singleton
    fun provideCategoryRepository(db: StoreDatabase): CategoryRepository =
        CategoryRepository(db.categoryDao())

    @Provides
    @Singleton  // ✅ Добавляем @Singleton
    fun providePrefs(@ApplicationContext context: Context): UserPrefs =
        UserPrefs(context)

    @Provides
    @Singleton
    fun provideProductRepository(db: StoreDatabase) = ProductRepository(db.productDao())
}