package com.example.kel4_pariwisatadigital

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.view.MenuProvider
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import com.example.kel4_pariwisatadigital.adapter.TravelTabsAdapter
import com.example.kel4_pariwisatadigital.databinding.FragmentHomeBinding
import com.example.kel4_pariwisatadigital.tutorial.TutorialTravelActivity
import com.google.android.material.tabs.TabLayoutMediator

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // 1. SharedPreferences (Modul 9): Cek apakah tutorial sudah pernah dilihat
        val sharedPref = requireContext().getSharedPreferences("tutorial_pref", Context.MODE_PRIVATE)
        val isTutorialSeen = sharedPref.getBoolean("is_tutorial_seen", false)

        if (!isTutorialSeen) {
            val intent = Intent(requireContext(), TutorialTravelActivity::class.java)
            startActivity(intent)
        }

        // 2. MenuProvider (Modul 9): Menambahkan ikon Info di Toolbar
        requireActivity().addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.menu_info, menu)
            }

            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                return when (menuItem.itemId) {
                    R.id.action_info -> {
                        val intent = Intent(requireContext(), TutorialTravelActivity::class.java)
                        startActivity(intent)
                        true
                    }
                    else -> false
                }
            }
        }, viewLifecycleOwner, Lifecycle.State.RESUMED)

        // 3. Klik Profil (Tombol Manual untuk membuka Tutorial)
        binding.ivProfile.setOnClickListener {
            val intent = Intent(requireContext(), TutorialTravelActivity::class.java)
            startActivity(intent)
        }

        // 4. TabLayout & ViewPager2 (Modul 10): Kategori Explore, Beach, dan Mountain
        val tabsAdapter = TravelTabsAdapter(this)
        binding.viewPagerHome.adapter = tabsAdapter

        TabLayoutMediator(binding.tabLayoutHome, binding.viewPagerHome) { tab, position ->
            when (position) {
                0 -> {
                    tab.text = "Explore"
                    tab.setIcon(R.drawable.ic_explore)
                }
                1 -> {
                    tab.text = "Beach"
                    tab.setIcon(R.drawable.ic_pulau)
                    val badge = tab.orCreateBadge
                    badge.number = 5
                    badge.backgroundColor = ContextCompat.getColor(requireContext(), R.color.forest_green)
                    badge.badgeTextColor = ContextCompat.getColor(requireContext(), R.color.white)
                }
                2 -> {
                    tab.text = "Mountain"
                    tab.setIcon(R.drawable.ic_alam)
                    val badge = tab.orCreateBadge
                    badge.number = 5
                    badge.backgroundColor = ContextCompat.getColor(requireContext(), R.color.forest_green)
                    badge.badgeTextColor = ContextCompat.getColor(requireContext(), R.color.white)
                }
            }
        }.attach()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}