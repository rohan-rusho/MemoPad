package com.noteyouray354hp.memopad.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.navigation.findNavController
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.noteyouray354hp.memopad.R
import com.noteyouray354hp.memopad.data.Memo
import com.noteyouray354hp.memopad.databinding.ItemMemoCardPremiumBinding

class PinnedMemoAdapter : ListAdapter<Memo, PinnedMemoAdapter.PinnedViewHolder>(PinnedDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PinnedViewHolder {
        val binding = ItemMemoCardPremiumBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return PinnedViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PinnedViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class PinnedViewHolder(private val binding: ItemMemoCardPremiumBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(memo: Memo) {
            binding.tvMemoTitle.text = memo.title
            binding.tvMemoSnippet.text = memo.content
            binding.chipCategory.text = memo.category.uppercase()
            
            binding.root.setOnClickListener { 
                val bundle = bundleOf("memoId" to memo.id)
                it.findNavController().navigate(R.id.action_homeFragment_to_detailFragment, bundle)
            }
        }
    }

    class PinnedDiffCallback : DiffUtil.ItemCallback<Memo>() {
        override fun areItemsTheSame(oldItem: Memo, newItem: Memo): Boolean =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Memo, newItem: Memo): Boolean =
            oldItem == newItem
    }
}
