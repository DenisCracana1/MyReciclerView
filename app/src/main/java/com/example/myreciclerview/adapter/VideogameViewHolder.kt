package com.example.myreciclerview.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.myreciclerview.Videogame
import com.bumptech.glide.Glide
import com.example.myreciclerview.databinding.ItemVideogameBinding


class VideogameViewHolder(view: View) :RecyclerView.ViewHolder(view){

    val binding = ItemVideogameBinding.bind(view)

    //Aquesta funció pot tenir qualsevol nom i es cridarà per cada item de la llista autmaticament
    fun render(videogameModel:Videogame, onClickListener:(Videogame)->Unit)
    {
        binding.tvPlatformName.text = videogameModel.platform
        binding.tvGenre.text = videogameModel.genre
        binding.tvFrontPage.text = videogameModel.videogame  // ← único cambio

        //Fem servir la llibreria Glide per importar fotos a partir d'una URL
        Glide.with(binding.ivVideogame).load(videogameModel.front_page).into(binding.ivVideogame)
        //itemView fa referènia a tota la superficie de l'item
        itemView.setOnClickListener{onClickListener(videogameModel)}
    }
}