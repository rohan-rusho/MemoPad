package com.noteyouray354hp.memopad.adapter

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.noteyouray354hp.memopad.ui.DashboardFragment
import com.noteyouray354hp.memopad.ui.HistoryFragment
import com.noteyouray354hp.memopad.ui.MemosFragment
import com.noteyouray354hp.memopad.ui.SettingsFragment

class MainPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
    override fun getItemCount(): Int = 4

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> DashboardFragment()
            1 -> MemosFragment()
            2 -> HistoryFragment()
            3 -> SettingsFragment()
            else -> DashboardFragment()
        }
    }
}
