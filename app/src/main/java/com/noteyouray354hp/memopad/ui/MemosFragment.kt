package com.noteyouray354hp.memopad.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.noteyouray354hp.memopad.R
import com.noteyouray354hp.memopad.adapter.MemoAdapter
import com.noteyouray354hp.memopad.databinding.FragmentMemosBinding
import com.noteyouray354hp.memopad.viewmodel.MemoViewModel

class MemosFragment : Fragment() {

    private var _binding: FragmentMemosBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MemoViewModel by viewModels()
    private lateinit var memoAdapter: MemoAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMemosBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        memoAdapter = MemoAdapter(
            onDoneClick = { memo ->
                viewModel.update(memo.copy(isCompleted = true))
            }
        )

        binding.rvMemos.apply {
            adapter = memoAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        viewModel.activeMemos.observe(viewLifecycleOwner) { memos ->
            val selectedChipId = binding.chipGroupFilter.checkedChipId
            val filteredMemos = if (selectedChipId != View.NO_ID) {
                val chip = binding.chipGroupFilter.findViewById<com.google.android.material.chip.Chip>(selectedChipId)
                val category = chip.text.toString()
                if (category == "All") memos else memos.filter { it.category == category }
            } else {
                memos
            }
            memoAdapter.submitList(filteredMemos)
        }

        binding.chipGroupFilter.setOnCheckedStateChangeListener { group, checkedIds ->
            val memos = viewModel.activeMemos.value ?: return@setOnCheckedStateChangeListener
            val selectedChipId = if (checkedIds.isNotEmpty()) checkedIds[0] else View.NO_ID
            val filteredMemos = if (selectedChipId != View.NO_ID) {
                val chip = group.findViewById<com.google.android.material.chip.Chip>(selectedChipId)
                val category = chip.text.toString()
                if (category == "All") memos else memos.filter { it.category == category }
            } else {
                memos
            }
            memoAdapter.submitList(filteredMemos)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
