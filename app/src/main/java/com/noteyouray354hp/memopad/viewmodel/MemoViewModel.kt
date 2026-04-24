package com.noteyouray354hp.memopad.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.noteyouray354hp.memopad.data.Memo
import com.noteyouray354hp.memopad.data.MemoDatabase
import com.noteyouray354hp.memopad.data.MemoRepository
import kotlinx.coroutines.launch

class MemoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: MemoRepository
    val activeMemos: LiveData<List<Memo>>
    val completedMemos: LiveData<List<Memo>>
    val pinnedMemos: LiveData<List<Memo>>

    init {
        val memoDao = MemoDatabase.getDatabase(application).memoDao()
        repository = MemoRepository(memoDao)
        activeMemos = repository.activeMemos
        completedMemos = repository.completedMemos
        pinnedMemos = repository.pinnedMemos
    }

    fun insert(memo: Memo) = viewModelScope.launch {
        repository.insert(memo)
    }

    fun update(memo: Memo) = viewModelScope.launch {
        repository.update(memo)
    }

    fun delete(memo: Memo) = viewModelScope.launch {
        repository.delete(memo)
    }

    fun deleteAll() = viewModelScope.launch {
        repository.deleteAll()
    }
}
