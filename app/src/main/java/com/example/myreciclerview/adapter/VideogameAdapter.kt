package com.example.myreciclerview.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myreciclerview.Videogame
import  com.example.myreciclerview.R

//Adjuntem una lambda expressió per poder adjuntar la funció per cada item
class VideogameAdapter(private val videogameList:List<Videogame>, private val onClickListener:(Videogame)->Unit):RecyclerView.Adapter<VideogameViewHolder>() {
    //Retornarà un ViewHolder per cada item de la llista superHeroList
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideogameViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        //Li assignem el layout definit específicament per cada element
        return VideogameViewHolder(layoutInflater.inflate(R.layout.item_videogame,parent,false))
    }

    //Per cada item el que farà és cridar el mètode render
    override fun onBindViewHolder(holder: VideogameViewHolder, position: Int) {
        val item = videogameList[position]

        //Cridem el mètode definit al ViewHolder
        holder.render(item,onClickListener)
    }

    override fun getItemCount(): Int = videogameList.size

}