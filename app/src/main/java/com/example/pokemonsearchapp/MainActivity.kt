package com.example.pokemonsearchapp

import android.os.Bundle
import android.view.View
import android.view.inputmethod.EditorInfo
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.example.pokemonsearchapp.databinding.ActivityMainBinding
import com.example.pokemonsearchapp.model.Pokemon
import com.example.pokemonsearchapp.network.RetrofitClient
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
    }

    private fun setupUI() {
        // Search button click
        binding.btnSearch.setOnClickListener {
            searchPokemon()
        }

        // Search on keyboard action
        binding.etPokemonName.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                searchPokemon()
                true
            } else {
                false
            }
        }
    }

    private fun searchPokemon() {
        val pokemonName = binding.etPokemonName.text.toString().trim().lowercase()
        
        if (pokemonName.isEmpty()) {
            Toast.makeText(this, "Por favor ingresa un nombre de Pokémon", Toast.LENGTH_SHORT).show()
            return
        }

        showLoading(true)
        hidePokemonCard()

        lifecycleScope.launch {
            try {
                val pokemon = RetrofitClient.pokeApiService.getPokemon(pokemonName)
                displayPokemon(pokemon)
            } catch (e: Exception) {
                showError("No se encontró el Pokémon \"$pokemonName\"")
            } finally {
                showLoading(false)
            }
        }
    }

    private fun displayPokemon(pokemon: Pokemon) {
        binding.apply {
            // Show card
            cardPokemon.visibility = View.VISIBLE
            
            // Pokemon name and ID
            tvPokemonName.text = pokemon.name.replaceFirstChar { it.uppercase() }
            tvPokemonId.text = "#${pokemon.id.toString().padStart(3, '0')}"

            // Load image
            val imageUrl = pokemon.sprites.other?.officialArtwork?.frontDefault 
                ?: pokemon.sprites.frontDefault
            
            Glide.with(this@MainActivity)
                .load(imageUrl)
                .placeholder(R.drawable.pokeball_placeholder)
                .error(R.drawable.pokeball_placeholder)
                .into(ivPokemon)

            // Types
            val types = pokemon.types.joinToString(" / ") { 
                it.type.name.replaceFirstChar { char -> char.uppercase() } 
            }
            tvTypes.text = types

            // Set type color
            val primaryType = pokemon.types.firstOrNull()?.type?.name ?: "normal"
            val typeColor = getTypeColor(primaryType)
            cardPokemon.setCardBackgroundColor(getColor(typeColor))

            // Stats
            val hp = pokemon.stats.find { it.stat.name == "hp" }?.baseStat ?: 0
            val attack = pokemon.stats.find { it.stat.name == "attack" }?.baseStat ?: 0
            val defense = pokemon.stats.find { it.stat.name == "defense" }?.baseStat ?: 0
            val spAttack = pokemon.stats.find { it.stat.name == "special-attack" }?.baseStat ?: 0
            val spDefense = pokemon.stats.find { it.stat.name == "special-defense" }?.baseStat ?: 0
            val speed = pokemon.stats.find { it.stat.name == "speed" }?.baseStat ?: 0

            tvHp.text = hp.toString()
            tvAttack.text = attack.toString()
            tvDefense.text = defense.toString()
            tvSpAttack.text = spAttack.toString()
            tvSpDefense.text = spDefense.toString()
            tvSpeed.text = speed.toString()

            progressHp.progress = hp
            progressAttack.progress = attack
            progressDefense.progress = defense
            progressSpAttack.progress = spAttack
            progressSpDefense.progress = spDefense
            progressSpeed.progress = speed

            // Height and Weight
            val heightInMeters = pokemon.height / 10.0
            val weightInKg = pokemon.weight / 10.0
            tvHeight.text = String.format("%.1f m", heightInMeters)
            tvWeight.text = String.format("%.1f kg", weightInKg)
        }
    }

    private fun getTypeColor(type: String): Int {
        return when (type.lowercase()) {
            "normal" -> R.color.type_normal
            "fire" -> R.color.type_fire
            "water" -> R.color.type_water
            "electric" -> R.color.type_electric
            "grass" -> R.color.type_grass
            "ice" -> R.color.type_ice
            "fighting" -> R.color.type_fighting
            "poison" -> R.color.type_poison
            "ground" -> R.color.type_ground
            "flying" -> R.color.type_flying
            "psychic" -> R.color.type_psychic
            "bug" -> R.color.type_bug
            "rock" -> R.color.type_rock
            "ghost" -> R.color.type_ghost
            "dragon" -> R.color.type_dragon
            "dark" -> R.color.type_dark
            "steel" -> R.color.type_steel
            "fairy" -> R.color.type_fairy
            else -> R.color.type_normal
        }
    }

    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
    }

    private fun hidePokemonCard() {
        binding.cardPokemon.visibility = View.GONE
    }

    private fun showError(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_LONG).show()
    }
}
