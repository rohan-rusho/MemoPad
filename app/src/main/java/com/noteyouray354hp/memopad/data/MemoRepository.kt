package com.noteyouray354hp.memopad.data

import androidx.lifecycle.LiveData

class MemoRepository(private val memoDao: MemoDao) {

    val activeMemos: LiveData<List<Memo>> = memoDao.getActiveMemos()
    val completedMemos: LiveData<List<Memo>> = memoDao.getCompletedMemos()
    val pinnedMemos: LiveData<List<Memo>> = memoDao.getPinnedMemos()

    suspend fun insert(memo: Memo) {
        memoDao.insertMemo(memo)
    }

    suspend fun update(memo: Memo) {
        memoDao.updateMemo(memo)
    }

    suspend fun delete(memo: Memo) {
        memoDao.deleteMemo(memo)
    }

    suspend fun deleteAll() {
        memoDao.deleteAllMemos()
    }
}
