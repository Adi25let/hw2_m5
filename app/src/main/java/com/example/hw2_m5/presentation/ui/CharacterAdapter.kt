package com.example.hw2_m5.presentation.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.hw2_m5.domain.model.Character
import com.example.hw2_m5.databinding.ItemCharacterBinding

class CharacterAdapter(
    private val characters: List<Character>
) : RecyclerView.Adapter<CharacterAdapter.CharacterViewHolder>() {
    inner class CharacterViewHolder(private val binding: ItemCharacterBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(character: Character) {
            Glide.with(binding.ivCharacterImage.context)
                .load(character.image)
                .into(binding.ivCharacterImage)

            binding.tvName.text = character.name

            val statusColor = when (character.status) {
                "Alive" -> "🟢"
                "Dead" -> "🔴"
                else -> "⚫"
            }
            binding.tvStatusSpecies.text = "$statusColor ${character.status} - ${character.species}"
            binding.tvLastLocation.text = character.location.name
            binding.tvFirstEpisode.text = "Episode ${character.id % 5 + 1}"
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CharacterViewHolder {
        val binding = ItemCharacterBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CharacterViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CharacterViewHolder, position: Int) {
        holder.bind(characters[position])
    }
    override fun getItemCount() = characters.size
}