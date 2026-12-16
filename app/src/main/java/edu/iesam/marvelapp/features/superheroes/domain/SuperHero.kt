package edu.iesam.marvelapp.features.superheroes.domain

import kotlinx.serialization.Serializable

@Serializable
data class SuperHero (
    val id: String,
    val name: String,
    val slug: String,
    val urlimage: String,
    val occupation: String = ""
)