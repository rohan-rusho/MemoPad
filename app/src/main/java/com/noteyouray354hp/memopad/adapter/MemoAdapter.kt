package com.noteyouray354hp.memopad.adapter

import android.text.format.DateUtils
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.navigation.findNavController
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.noteyouray354hp.memopad.R
import com.noteyouray354hp.memopad.data.Memo
import com.noteyouray354hp.memopad.databinding.ItemMemoListPremiumBinding

class MemoAdapter(
    private val onDoneClick: (Memo) -> Unit
) : ListAdapter<Memo, MemoAdapter.MemoViewHolder>(MemoDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MemoViewHolder {
        val binding = ItemMemoListPremiumBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return MemoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MemoViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class MemoViewHolder(private val binding: ItemMemoListPremiumBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(memo: Memo) {
            binding.tvMemoTitle.text = memo.title
            binding.tvMemoSnippet.text = memo.content
            binding.tvTime.text = DateUtils.getRelativeTimeSpanString(memo.updatedAt)

            // Show/Hide done button based on completion status
            binding.btnDone.visibility = if (memo.isCompleted) View.GONE else View.VISIBLE

            binding.root.setOnClickListener { 
                val bundle = bundleOf("memoId" to memo.id)
                it.findNavController().navigate(R.id.action_homeFragment_to_detailFragment, bundle)
            }
            binding.btnDone.setOnClickListener { onDoneClick(memo) }
        }
    }

    class MemoDiffCallback : DiffUtil.ItemCallback<Memo>() {
        override fun areItemsTheSame(oldItem: Memo, newItem: Memo): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Memo, newItem: Memo): Boolean =
            oldItem == newItem
    }
}
