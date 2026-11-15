
package com.example.kel4_pariwisatadigital.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.kel4_pariwisatadigital.R
import com.example.kel4_pariwisatadigital.model.DestinationModel

class SearchDestinationAdapter(
    private val onItemClick: (DestinationModel) -> Unit
) : RecyclerView.Adapter<SearchDestinationAdapter.DestinationViewHolder>() {

    private val destinations = mutableListOf<DestinationModel>()

    class DestinationViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val image: ImageView = itemView.findViewById(R.id.ivDestination)
        val category: TextView = itemView.findViewById(R.id.tvCategory)
        val name: TextView = itemView.findViewById(R.id.tvDestinationName)
        val location: TextView = itemView.findViewById(R.id.tvDestinationLocation)
        val rating: TextView = itemView.findViewById(R.id.tvRating)
        val price: TextView = itemView.findViewById(R.id.tvPrice)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): DestinationViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_search_destination, parent, false)

        return DestinationViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: DestinationViewHolder,
        position: Int
    ) {
        val destination = destinations[position]

        holder.name.text = destination.name
        holder.location.text = destination.location
        holder.category.text = destination.category
        holder.rating.text = "★ ${destination.rating}"
        holder.price.text = destination.price

        Glide.with(holder.itemView.context)
            .load(destination.imageUrl)
            .centerCrop()
            .placeholder(android.R.drawable.ic_menu_gallery)
            .error(android.R.drawable.ic_menu_gallery)
            .into(holder.image)

        holder.itemView.setOnClickListener {
            onItemClick(destination)
        }
    }

    override fun getItemCount(): Int = destinations.size

    fun submitList(newList: List<DestinationModel>) {
        destinations.clear()
        destinations.addAll(newList)
        notifyDataSetChanged()
    }
}
