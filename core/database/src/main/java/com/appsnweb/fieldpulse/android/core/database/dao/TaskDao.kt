package com.appsnweb.fieldpulse.android.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.appsnweb.fieldpulse.android.core.database.entity.TaskEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    @Query("SELECT * FROM tasks ORDER BY updatedAt DESC")
    fun getAllTasksFlow(): Flow<List<TaskEntity>>

    @Query("SELECT * FROM tasks WHERE id = :taskId")
    suspend fun getTaskById(taskId: String): TaskEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTasks(tasks: List<TaskEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTask(task: TaskEntity)

    @Query("UPDATE tasks SET status = :status, isPendingSync = 1 WHERE id = :taskId")
    suspend fun updateTaskStatusLocally(taskId: String, status: String)

    @Query("UPDATE tasks SET formResponse = :formResponse, isPendingSync = 1 WHERE id = :taskId")
    suspend fun updateFormResponseLocally(taskId: String, formResponse: String)

    @Query("DELETE FROM tasks")
    suspend fun clearTasks()
}