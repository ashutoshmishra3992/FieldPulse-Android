package com.appsnweb.fieldpulse.android.core.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.appsnweb.fieldpulse.android.core.database.dao.MutationDao
import com.appsnweb.fieldpulse.android.core.database.dao.TaskDao
import com.appsnweb.fieldpulse.android.core.database.entity.OfflineMutationEntity
import com.appsnweb.fieldpulse.android.core.database.entity.TaskEntity

@Database(
    entities = [
        TaskEntity::class,
        OfflineMutationEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class FieldPulseDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
    abstract fun mutationDao(): MutationDao
}