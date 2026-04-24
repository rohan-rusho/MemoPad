package com.noteyouray354hp.memopad.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.children
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.google.android.material.chip.Chip
import com.noteyouray354hp.memopad.data.Memo
import com.noteyouray354hp.memopad.databinding.FragmentEditorBinding
import com.noteyouray354hp.memopad.viewmodel.MemoViewModel

class EditorFragment : Fragment() {

    private var _binding: FragmentEditorBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MemoViewModel by viewModels()
    private var editingMemoId: Int = -1

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentEditorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        editingMemoId = arguments?.getInt("memoId") ?: -1

        if (editingMemoId != -1) {
            viewModel.activeMemos.observe(viewLifecycleOwner) { memos ->
                memos.find { it.id == editingMemoId }?.let { loadMemoForEditing(it) }
            }
            viewModel.completedMemos.observe(viewLifecycleOwner) { memos ->
                memos.find { it.id == editingMemoId }?.let { loadMemoForEditing(it) }
            }
        }

        binding.btnSaveMemo.setOnClickListener {
            val title = binding.etMemoTitle.text.toString()
            val content = binding.etMemoContent.text.toString()

            val selectedChipId = binding.cgTags.checkedChipId
            val category = if (selectedChipId != View.NO_ID) {
                val chip = binding.cgTags.findViewById<Chip>(selectedChipId)
                chip.text.toString().removePrefix("# ")
            } else {
                "General"
            }

            if (title.isNotEmpty() && content.isNotEmpty()) {
                if (editingMemoId == -1) {
                    val memo = Memo(
                        title = title,
                        content = content,
                        category = category,
                        createdAt = System.currentTimeMillis(),
                        updatedAt = System.currentTimeMillis(),
                        isPinned = binding.cbPinMemo.isChecked,
                        isCompleted = false
                    )
                    viewModel.insert(memo)
                } else {
                    val currentMemo = viewModel.activeMemos.value?.find { it.id == editingMemoId }
                        ?: viewModel.completedMemos.value?.find { it.id == editingMemoId }
                    
                    currentMemo?.let {
                        val updatedMemo = it.copy(
                            title = title,
                            content = content,
                            category = category,
                            updatedAt = System.currentTimeMillis(),
                            isPinned = binding.cbPinMemo.isChecked
                        )
                        viewModel.update(updatedMemo)
                    }
                }
                findNavController().navigateUp()
            }
        }

        binding.cardDelete.setOnClickListener {
            if (editingMemoId != -1) {
                val currentMemo = viewModel.activeMemos.value?.find { it.id == editingMemoId }
                    ?: viewModel.completedMemos.value?.find { it.id == editingMemoId }
                currentMemo?.let { viewModel.delete(it) }
            }
            findNavController().navigateUp()
        }
        
        binding.cardDelete.visibility = if (editingMemoId == -1) View.GONE else View.VISIBLE
    }

    private fun loadMemoForEditing(memo: Memo) {
        binding.etMemoTitle.setText(memo.title)
        binding.etMemoContent.setText(memo.content)
        binding.cbPinMemo.isChecked = memo.isPinned
        
        // Select the correct chip
        for (i in 0 until binding.cgTags.childCount) {
            val chip = binding.cgTags.getChildAt(i) as? Chip
            if (chip?.text?.toString()?.removePrefix("# ") == memo.category) {
                chip.isChecked = true
                break
            }
        }
        
        binding.btnSaveMemo.text = "Update Memo"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
