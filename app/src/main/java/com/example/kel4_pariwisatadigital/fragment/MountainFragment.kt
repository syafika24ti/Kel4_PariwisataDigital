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
import com.example.kel4_pariwisatadigital.databinding.FragmentMountainBinding

class MountainFragment : Fragment() {

    private var _binding: FragmentMountainBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMountainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Filter hanya destinasi kategori "Mountain"
        val mountainList = DestinationData.getAllDestinations().filter {
            it.category.equals("Mountain", ignoreCase = true)
        }

        val adapter = DestinationAdapter(mountainList) { destination ->
            val intent = Intent(requireContext(), DetailActivity::class.java).apply {
                putExtra("EXTRA_NAME", destination.name)
                putExtra("EXTRA_LOCATION", destination.location)
                putExtra("EXTRA_RATING", destination.rating)
                putExtra("EXTRA_PRICE", destination.price)
                putExtra("EXTRA_IMAGE", destination.imageUrl)
            }
            startActivity(intent)
        }

        binding.rvMountain.apply {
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