package edu.iesam.marvelapp.features.superheroes.data

import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.domain.SuperHeroRepository

class SuperHeroDataRepository (private val superHeroXmlLocalDataSource: SuperHeroXmlLocalDataSource): SuperHeroRepository {
    override fun getAll(): List<SuperHero> {
        // return superHeroXmlLocalDataSource.findAll()

        return listOf(
            SuperHero("0", "SuperMan", "superman", "https..."),
            SuperHero("1", "SuperWomaan", "superWoman", "htpps"),
            SuperHero("2", "Aquaman", "aquaman", "htpps"),
            SuperHero("1", "hola", "hola", "htpps")

        )
    }
}