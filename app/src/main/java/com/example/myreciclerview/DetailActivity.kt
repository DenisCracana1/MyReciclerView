package com.example.myreciclerview

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.myreciclerview.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val name = intent.getStringExtra("VIDEOGAME_NAME")
        val platform = intent.getStringExtra("VIDEOGAME_PLATFORM")
        val genre = intent.getStringExtra("VIDEOGAME_GENRE")
        val image = intent.getStringExtra("VIDEOGAME_IMAGE")

        binding.tvDetailName.text = name
        binding.tvDetailPlatform.text = platform
        binding.tvDetailGenre.text = genre
        Glide.with(this).load(image).into(binding.ivDetailImage)

        // Al fer clic a la imatge torna al MainActivity
        binding.ivDetailImage.setOnClickListener {
            finish()
        }
    }
}