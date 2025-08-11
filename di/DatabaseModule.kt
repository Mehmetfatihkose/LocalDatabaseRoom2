package com.mehmetfatihkose.localdatabaseroom2.di

import android.content.Context
import androidx.room.Room
import com.mehmetfatihkose.localdatabaseroom2.data.local.AppDatabase
import com.mehmetfatihkose.localdatabaseroom2.data.local.UserDao
import com.mehmetfatihkose.localdatabaseroom2.data.local.CacheDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            "app_database"
        ).build()
    }
    
    @Provides
    fun provideUserDao(database: AppDatabase): UserDao {
        return database.userDao()
    }
    
    @Provides
    fun provideCacheDao(database: AppDatabase): CacheDao {
        return database.cacheDao()
    }
}