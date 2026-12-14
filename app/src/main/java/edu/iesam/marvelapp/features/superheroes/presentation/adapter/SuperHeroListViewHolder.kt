package edu.iesam.marvelapp.features.superheroes.presentation.adapter

import android.view.View
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import edu.iesam.marvelapp.R
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero

class SuperHeroListViewHolder (private val view: View) : RecyclerView.ViewHolder(view){

    fun bind(superHero : SuperHero){
        view.findViewById<TextView>(R.id.superHero_name).text = superHero.name
        view.findViewById<TextView>(R.id.superHero_slug).text = superHero.slug
        //TODO: queda pendiente por añadir la carga de imagen por URL
    }

}