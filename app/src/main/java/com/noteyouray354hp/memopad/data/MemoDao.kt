package com.noteyouray354hp.memopad.data

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface MemoDao {
    @Query("SELECT * FROM memos WHERE isCompleted = 0 ORDER BY updatedAt DESC")
    fun getActiveMemos(): LiveData<List<Memo>>

    @Query("SELECT * FROM memos WHERE isCompleted = 1 ORDER BY updatedAt DESC")
    fun getCompletedMemos(): LiveData<List<Memo>>

    @Query("SELECT * FROM memos WHERE isPinned = 1 AND isCompleted = 0 ORDER BY updatedAt DESC")
    fun getPinnedMemos(): LiveData<List<Memo>>

    @Query("SELECT * FROM memos WHERE category = :category AND isCompleted = 0 ORDER BY updatedAt DESC")
    fun getMemosByCategory(category: String): LiveData<List<Memo>>

    @Update
    suspend fun updateMemo(memo: Memo)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMemo(memo: Memo)

    @Delete
    suspend fun deleteMemo(memo: Memo)

    @Query("DELETE FROM memos")
    suspend fun deleteAllMemos()
}
