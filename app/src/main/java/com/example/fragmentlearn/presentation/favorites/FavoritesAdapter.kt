package com.example.fragmentlearn.presentation.favorites

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fragmentlearn.databinding.ItemFavoriteBinding

/**
 * Классический адаптер RecyclerView для старого View-стека:
 * - [onCreateViewHolder] надувает разметку ОДИН раз на переиспользуемый ViewHolder;
 * - [onBindViewHolder] лишь подставляет данные в уже готовые View при скролле.
 * Никакого DiffUtil/ListAdapter - список статичный, этого достаточно для учебного примера.
 */
class FavoritesAdapter(private val items: List<FavoriteItem>) :
    RecyclerView.Adapter<FavoritesAdapter.FavoriteViewHolder>() {

    class FavoriteViewHolder(val binding: ItemFavoriteBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavoriteViewHolder {
        val binding = ItemFavoriteBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return FavoriteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FavoriteViewHolder, position: Int) {
        val item = items[position]
        holder.binding.itemTitleTextView.text = item.title
        holder.binding.itemSubtitleTextView.text = item.subtitle
    }

    override fun getItemCount(): Int = items.size
}