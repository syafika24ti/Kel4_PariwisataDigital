package com.example.kel4_pariwisatadigital.adapter

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.kel4_pariwisatadigital.fragment.BeachFragment
import com.example.kel4_pariwisatadigital.fragment.ExploreFragment
import com.example.kel4_pariwisatadigital.fragment.MountainFragment

class TravelTabsAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {

    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> ExploreFragment()
            1 -> BeachFragment()
            2 -> MountainFragment()
            else -> ExploreFragment()
        }
    }
}