package com.appsnweb.fieldpulse.android.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.appsnweb.fieldpulse.android.core.database.entity.OfflineMutationEntity

@Dao
interface MutationDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMutation(mutation: OfflineMutationEntity)

    @Query("SELECT * FROM offline_mutations ORDER BY createdAtMillis ASC")
    suspend fun getAllPendingMutations(): List<OfflineMutationEntity>

    @Query("DELETE FROM offline_mutations WHERE id IN (:mutationIds)")
    suspend fun deleteMutationsByIds(mutationIds: List<Long>)

    @Query("DELETE FROM offline_mutations")
    suspend fun clearAllMutations()
}