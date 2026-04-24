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
import com.noteyouray354hp.memopad.adapter.PinnedMemoAdapter
import com.noteyouray354hp.memopad.databinding.FragmentDashboardBinding
import com.noteyouray354hp.memopad.viewmodel.MemoViewModel
import java.util.Calendar

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MemoViewModel by viewModels()

    private lateinit var pinnedAdapter: PinnedMemoAdapter
    private lateinit var recentAdapter: MemoAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerViews()

        viewModel.activeMemos.observe(viewLifecycleOwner) { memos ->
            binding.tvNoteCount.text = "${memos.size} notes"

            val todayStart = Calendar.getInstance().apply {
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }.timeInMillis

            val updatedTodayCount = memos.count { it.updatedAt >= todayStart }
            binding.tvUpdatedToday.text = "$updatedTodayCount updated today"

            recentAdapter.submitList(memos.take(5)) // Show only top 5 recent
        }

        viewModel.pinnedMemos.observe(viewLifecycleOwner) { pinned ->
            pinnedAdapter.submitList(pinned)
            binding.tvPinnedTitle.visibility = if (pinned.isEmpty()) View.GONE else View.VISIBLE
            binding.btnViewAllPinned.visibility = if (pinned.isEmpty()) View.GONE else View.VISIBLE
        }

        binding.fabNewMemo.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_editorFragment)
        }

        binding.btnViewAllPinned.setOnClickListener {
            (parentFragment as? HomeFragment)?.switchToTab(R.id.memosFragment)
        }

        setupQuickActions()
    }

    private fun setupRecyclerViews() {
        pinnedAdapter = PinnedMemoAdapter()
        binding.rvPinnedMemos.apply {
            adapter = pinnedAdapter
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        }

        recentAdapter = MemoAdapter(
            onDoneClick = { memo ->
                viewModel.update(memo.copy(isCompleted = true))
            }
        )
        binding.rvRecentMemos.apply {
            adapter = recentAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun setupQuickActions() {
        // New Memo
        binding.actionNew.ivIcon.setImageResource(R.drawable.ic_premium_edit)
        binding.actionNew.tvLabel.text = "New"
        binding.actionNew.root.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_editorFragment)
        }

        // History (Replacing Voice)
        binding.actionVoice.ivIcon.setImageResource(R.drawable.ic_premium_history)
        binding.actionVoice.tvLabel.text = "History"
        binding.actionVoice.root.setOnClickListener {
            (parentFragment as? HomeFragment)?.switchToTab(R.id.historyFragment)
        }

        // Checklist
        binding.actionList.ivIcon.setImageResource(R.drawable.ic_premium_list)
        binding.actionList.tvLabel.text = "Memos"
        binding.actionList.root.setOnClickListener {
            (parentFragment as? HomeFragment)?.switchToTab(R.id.memosFragment)
        }

        // Settings (Replacing Starred)
        binding.actionFavs.ivIcon.setImageResource(R.drawable.ic_premium_settings)
        binding.actionFavs.tvLabel.text = "Settings"
        binding.actionFavs.root.setOnClickListener {
            (parentFragment as? HomeFragment)?.switchToTab(R.id.settingsFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
