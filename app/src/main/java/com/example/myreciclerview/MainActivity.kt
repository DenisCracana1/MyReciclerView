package com.example.myreciclerview

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myreciclerview.adapter.VideogameAdapter
import com.example.myreciclerview.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initRecyclerView()
    }

    fun initRecyclerView() {
        binding.recyclerVideogame.layoutManager = LinearLayoutManager(this)
        binding.recyclerVideogame.adapter = VideogameAdapter(VideogameProvider.videogameLists) { videogame ->
            onItemSelected(videogame)
        }
    }

    fun onItemSelected(videogame: Videogame) {
        // Obrim el DetailActivity i li enviem les dades del joc seleccionat
        val intent = Intent(this, DetailActivity::class.java)
        intent.putExtra("VIDEOGAME_NAME", videogame.videogame)
        intent.putExtra("VIDEOGAME_PLATFORM", videogame.platform)
        intent.putExtra("VIDEOGAME_GENRE", videogame.genre)
        intent.putExtra("VIDEOGAME_IMAGE", videogame.front_page)
        startActivity(intent)
    }
}