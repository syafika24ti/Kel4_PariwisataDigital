package com.example.kel4_pariwisatadigital.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.kel4_pariwisatadigital.data.entity.FavoriteEntity
import com.example.kel4_pariwisatadigital.databinding.ItemFavoriteBinding

class FavoriteAdapter(
    private val onDelete: (FavoriteEntity) -> Unit
) : RecyclerView.Adapter<FavoriteAdapter.FavoriteViewHolder>() {

    private val favoriteList = mutableListOf<FavoriteEntity>()

    class FavoriteViewHolder(
        val binding: ItemFavoriteBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): FavoriteViewHolder {

        val binding = ItemFavoriteBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return FavoriteViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: FavoriteViewHolder,
        position: Int
    ) {

        val favorite = favoriteList[position]

        holder.binding.apply {

            tvFavoriteName.text = favorite.destinationName
            tvFavoriteLocation.text = favorite.location
            tvFavoriteRating.text = "★ ${favorite.rating}"

            Glide.with(ivFavoriteImage.context)
                .load(favorite.imageUrl)
                .centerCrop()
                .into(ivFavoriteImage)

            btnRemoveFavorite.setOnClickListener {
                onDelete(favorite)
            }
        }
    }

    override fun getItemCount(): Int = favoriteList.size

    fun submitList(newList: List<FavoriteEntity>) {
        favoriteList.clear()
        favoriteList.addAll(newList)
        notifyDataSetChanged()
    }
}
