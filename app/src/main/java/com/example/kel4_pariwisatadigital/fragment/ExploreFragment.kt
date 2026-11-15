package com.example.kel4_pariwisatadigital.fragment

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.kel4_pariwisatadigital.activity.DetailActivity
import com.example.kel4_pariwisatadigital.adapter.DestinationAdapter
import com.example.kel4_pariwisatadigital.data.DestinationData
import com.example.kel4_pariwisatadigital.databinding.FragmentExploreBinding

class ExploreFragment : Fragment() {

    private var _binding: FragmentExploreBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExploreBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Menampilkan seluruh destinasi (Beach & Mountain)
        val allDestinations = DestinationData.getAllDestinations()

        val adapter = DestinationAdapter(allDestinations) { destination ->
            val intent = Intent(requireContext(), DetailActivity::class.java).apply {
                putExtra("EXTRA_NAME", destination.name)
                putExtra("EXTRA_LOCATION", destination.location)
                putExtra("EXTRA_RATING", destination.rating)
                putExtra("EXTRA_PRICE", destination.price)
                putExtra("EXTRA_IMAGE", destination.imageUrl)
            }
            startActivity(intent)
        }

        binding.rvExplore.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            this.adapter = adapter
            setHasFixedSize(true)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}