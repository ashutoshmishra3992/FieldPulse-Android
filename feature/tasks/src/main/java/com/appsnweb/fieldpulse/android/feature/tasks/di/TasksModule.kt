package com.appsnweb.fieldpulse.android.feature.tasks.di

import com.appsnweb.fieldpulse.android.feature.tasks.data.api.TaskApiService
import com.appsnweb.fieldpulse.android.feature.tasks.data.repository.TaskRepositoryImpl
import com.appsnweb.fieldpulse.android.feature.tasks.domain.repository.TaskRepository
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class TasksModule {

    @Binds
    @Singleton
    abstract fun bindTaskRepository(
        taskRepositoryImpl: TaskRepositoryImpl
    ): TaskRepository

    companion object {
        @Provides
        @Singleton
        fun provideTaskApiService(retrofit: Retrofit): TaskApiService {
            return retrofit.create(TaskApiService::class.java)
        }
    }
}