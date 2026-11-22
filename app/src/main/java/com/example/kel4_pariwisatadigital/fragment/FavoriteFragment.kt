package com.example.kel4_pariwisatadigital.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kel4_pariwisatadigital.adapter.FavoriteAdapter
import com.example.kel4_pariwisatadigital.data.AppDatabase
import com.example.kel4_pariwisatadigital.databinding.FragmentFavoriteBinding
import kotlinx.coroutines.launch

class FavoriteFragment : Fragment() {

    private var _binding: FragmentFavoriteBinding? = null
    private val binding get() = _binding!!

    private lateinit var database: AppDatabase
    private lateinit var favoriteAdapter: FavoriteAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavoriteBinding.inflate(
            inflater,
            container,
            false
        )

        return binding.root
    }

    override fun onViewCreated(
        view: View,
        savedInstanceState: Bundle?
    ) {
        super.onViewCreated(view, savedInstanceState)

        database = AppDatabase.getInstance(requireContext())

        favoriteAdapter = FavoriteAdapter { favorite ->

            viewLifecycleOwner.lifecycleScope.launch {
                database.favoriteDao().delete(favorite)
                loadFavorites()
            }
        }

        binding.rvFavorites.layoutManager =
            LinearLayoutManager(requireContext())

        binding.rvFavorites.adapter = favoriteAdapter

        loadFavorites()
    }

    private fun loadFavorites() {
        viewLifecycleOwner.lifecycleScope.launch {

            val favorites = database.favoriteDao().getAll()

            favoriteAdapter.submitList(favorites)

            binding.tvEmptyFavorite.visibility =
                if (favorites.isEmpty()) {
                    View.VISIBLE
                } else {
                    View.GONE
                }

            binding.rvFavorites.visibility =
                if (favorites.isEmpty()) {
                    View.GONE
                } else {
                    View.VISIBLE
                }
        }
    }

    override fun onResume() {
        super.onResume()

        if (::database.isInitialized && _binding != null) {
            loadFavorites()
        }
    }

    override fun onDestroyView() {
        binding.rvFavorites.adapter = null
        _binding = null
        super.onDestroyView()
    }
}
