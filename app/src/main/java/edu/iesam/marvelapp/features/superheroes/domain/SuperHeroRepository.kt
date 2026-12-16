package edu.iesam.marvelapp.features.superheroes.domain

interface SuperHeroRepository {
    suspend fun getAll(): List<SuperHero>

}