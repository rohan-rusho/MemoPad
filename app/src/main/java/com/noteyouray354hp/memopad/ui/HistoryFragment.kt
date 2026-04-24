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
import com.noteyouray354hp.memopad.databinding.FragmentHistoryBinding
import com.noteyouray354hp.memopad.viewmodel.MemoViewModel

class HistoryFragment : Fragment() {

    private var _binding: FragmentHistoryBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MemoViewModel by viewModels()
    private lateinit var memoAdapter: MemoAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHistoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        memoAdapter = MemoAdapter(
            onDoneClick = { memo ->
                // Maybe "Restore" or "Archive" or just leave as is
                viewModel.update(memo.copy(isCompleted = false))
            }
        )

        binding.rvHistory.apply {
            adapter = memoAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        viewModel.completedMemos.observe(viewLifecycleOwner) { memos ->
            memoAdapter.submitList(memos)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
