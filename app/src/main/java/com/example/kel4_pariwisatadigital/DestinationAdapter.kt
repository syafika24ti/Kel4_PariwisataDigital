package com.example.kel4_pariwisatadigital.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.kel4_pariwisatadigital.R
import com.example.kel4_pariwisatadigital.databinding.ItemDestinationBinding
import com.example.kel4_pariwisatadigital.model.DestinationModel
import com.example.kel4_pariwisatadigital.adapter.DestinationAdapter

class DestinationAdapter(
    private val destinationList: List<DestinationModel>,
    private val onItemClick: (DestinationModel) -> Unit
) : RecyclerView.Adapter<DestinationAdapter.DestinationViewHolder>() {

    inner class DestinationViewHolder(val binding: ItemDestinationBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DestinationViewHolder {
        val binding = ItemDestinationBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return DestinationViewHolder(binding)
    }

    override fun onBindViewHolder(holder: DestinationViewHolder, position: Int) {
        val destination = destinationList[position]

        holder.binding.apply {
            tvDestinationName.text = destination.name
            tvDestinationLocation.text = destination.location
            tvRating.text = destination.rating

            // Memuat gambar destinasi menggunakan Glide
            Glide.with(holder.itemView.context)
                .load(destination.imageUrl)
                .placeholder(R.color.sage_mist)
                .error(R.color.forest_green_light)
                .centerCrop()
                .into(ivDestination)

            // Menangani klik pada item kartu destinasi
            root.setOnClickListener {
                onItemClick(destination)
            }
        }
    }

    override fun getItemCount(): Int = destinationList.size
}