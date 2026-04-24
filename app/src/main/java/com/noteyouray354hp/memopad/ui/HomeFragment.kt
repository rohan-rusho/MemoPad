package com.noteyouray354hp.memopad.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.viewpager2.widget.ViewPager2
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.noteyouray354hp.memopad.R
import com.noteyouray354hp.memopad.adapter.MainPagerAdapter
import com.noteyouray354hp.memopad.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val pagerAdapter = MainPagerAdapter(this)
        binding.viewPager.adapter = pagerAdapter

        val bottomNav = requireActivity().findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // Sync ViewPager with Bottom Navigation
        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.dashboardFragment -> binding.viewPager.currentItem = 0
                R.id.memosFragment -> binding.viewPager.currentItem = 1
                R.id.historyFragment -> binding.viewPager.currentItem = 2
                R.id.settingsFragment -> binding.viewPager.currentItem = 3
            }
            true
        }

        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                bottomNav.menu.getItem(position).isChecked = true
                
                val title = when (position) {
                    0 -> "Dashboard"
                    1 -> "Memos"
                    2 -> "History"
                    3 -> "Settings"
                    else -> "MemoPad"
                }
                (requireActivity() as? androidx.appcompat.app.AppCompatActivity)?.supportActionBar?.title = title
            }
        })
    }

    fun switchToTab(itemId: Int) {
        val index = when (itemId) {
            R.id.dashboardFragment -> 0
            R.id.memosFragment -> 1
            R.id.historyFragment -> 2
            R.id.settingsFragment -> 3
            else -> 0
        }
        binding.viewPager.currentItem = index
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
