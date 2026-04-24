package com.noteyouray354hp.memopad.ui

import android.os.Bundle
import android.text.format.DateFormat
import android.text.format.DateUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.noteyouray354hp.memopad.R
import com.noteyouray354hp.memopad.data.Memo
import com.noteyouray354hp.memopad.databinding.FragmentDetailBinding
import com.noteyouray354hp.memopad.viewmodel.MemoViewModel
import java.util.Date

class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MemoViewModel by viewModels()
    private var currentMemo: Memo? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val memoId = arguments?.getInt("memoId") ?: -1
        
        if (memoId != -1) {
            viewModel.activeMemos.observe(viewLifecycleOwner) { memos ->
                memos.find { it.id == memoId }?.let { bindMemo(it) }
            }
            viewModel.completedMemos.observe(viewLifecycleOwner) { memos ->
                memos.find { it.id == memoId }?.let { bindMemo(it) }
            }
        }
        
        binding.btnMarkComplete.setOnClickListener {
            currentMemo?.let {
                viewModel.update(it.copy(isCompleted = true))
                findNavController().navigateUp()
            }
        }

        binding.btnDeleteMemo.setOnClickListener {
            currentMemo?.let {
                viewModel.delete(it)
                findNavController().navigateUp()
            }
        }

        binding.btnEditMemo.setOnClickListener {
            currentMemo?.let {
                val bundle = bundleOf("memoId" to it.id)
                findNavController().navigate(R.id.action_detailFragment_to_editorFragment, bundle)
            }
        }
    }

    private fun bindMemo(memo: Memo) {
        currentMemo = memo
        binding.tvDetailTitle.text = memo.title
        binding.tvDetailContent.text = memo.content
        binding.tvDetailCategory.text = memo.category.uppercase()
        binding.tvDetailType.text = memo.category
        
        binding.tvDetailCreated.text = DateFormat.getMediumDateFormat(requireContext()).format(Date(memo.createdAt))
        binding.tvDetailModified.text = DateUtils.getRelativeTimeSpanString(memo.updatedAt).toString()

        if (memo.isCompleted) {
            binding.btnMarkComplete.visibility = View.GONE
        } else {
            binding.btnMarkComplete.visibility = View.VISIBLE
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
