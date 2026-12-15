package edu.iesam.marvelapp.features.superheroes.data

import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.domain.SuperHeroRepository

class SuperHeroDataRepository(private val superHeroXmlLocalDataSource: SuperHeroXmlLocalDataSource) : SuperHeroRepository {

    override fun getAll(): List<SuperHero> {
        // Datos de prueba, como en la clase. La fuente local se conserva para después.
        // return superHeroXmlLocalDataSource.findAll()
        val imageBase = "https://cdn.jsdelivr.net/gh/akabab/superhero-api@0.3.0/api/images/sm/"
        return listOf(
            SuperHero("0", "SuperMan", "super-man", imageBase + "644-superman.jpg"),
            SuperHero("1", "SuperGirl", "super-girl", imageBase + "643-supergirl.jpg"),
            SuperHero("2", "SpiderMan", "spiderman", imageBase + "620-spider-man.jpg"),
            SuperHero("3", "BatMan", "batman", imageBase + "70-batman.jpg"),
            SuperHero("4", "BatMan2", "batman", imageBase + "70-batman.jpg"),
            SuperHero("5", "BatMan3", "batman", imageBase + "70-batman.jpg"),
            SuperHero("6", "BatMan4", "batman", imageBase + "70-batman.jpg"),
            SuperHero("7", "BatMan5", "batman", imageBase + "70-batman.jpg"),
            SuperHero("8", "BatMan6", "batman", imageBase + "70-batman.jpg"),
            SuperHero("9", "BatMan7", "batman", imageBase + "70-batman.jpg")
        )
    }
}
