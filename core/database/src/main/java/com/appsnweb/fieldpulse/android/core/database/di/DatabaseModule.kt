package com.appsnweb.fieldpulse.android.core.database.di

import android.content.Context
import androidx.room.Room
import com.appsnweb.fieldpulse.android.core.database.FieldPulseDatabase
import com.appsnweb.fieldpulse.android.core.database.dao.MutationDao
import com.appsnweb.fieldpulse.android.core.database.dao.TaskDao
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
    fun provideFieldPulseDatabase(
        @ApplicationContext context: Context
    ): FieldPulseDatabase {
        return Room.databaseBuilder(
            context,
            FieldPulseDatabase::class.java,
            "fieldpulse_offline.db"
        ).fallbackToDestructiveMigration()
            .build()
    }

    @Provides
    @Singleton
    fun provideTaskDao(database: FieldPulseDatabase): TaskDao {
        return database.taskDao()
    }

    @Provides
    @Singleton
    fun provideMutationDao(database: FieldPulseDatabase): MutationDao {
        return database.mutationDao()
    }
}