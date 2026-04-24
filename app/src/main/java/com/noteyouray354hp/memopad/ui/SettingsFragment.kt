package com.noteyouray354hp.memopad.ui

import android.app.Dialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.noteyouray354hp.memopad.R
import com.noteyouray354hp.memopad.databinding.DialogDeleteBinding
import com.noteyouray354hp.memopad.databinding.FragmentSettingsBinding
import com.noteyouray354hp.memopad.viewmodel.MemoViewModel

class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MemoViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnResetAll.setOnClickListener {
            showDeletePopup()
        }
    }

    private fun showDeletePopup() {
        val dialog = Dialog(requireContext())
        val dialogBinding = DialogDeleteBinding.inflate(layoutInflater)
        dialog.setContentView(dialogBinding.root)
        
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.window?.attributes?.windowAnimations = R.style.DialogAnimation

        dialogBinding.btnConfirmDelete.setOnClickListener {
            viewModel.deleteAll()
            Toast.makeText(requireContext(), "All data cleared", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        dialogBinding.btnCancelDelete.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
