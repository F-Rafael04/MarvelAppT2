package edu.iesam.marvelapp

import com.google.gson.Gson
import edu.iesam.marvelapp.features.superheroes.data.remote.SuperHeroApiModel
import edu.iesam.marvelapp.features.superheroes.data.remote.toDomain
import org.junit.Assert.assertEquals
import org.junit.Test

class SuperHeroApiModelTest {
    @Test
    fun mapsApiResponseToDomain() {
        val json = """{"id":2,"name":"Abe Sapien","slug":"2-abe-sapien","images":{"sm":"small.jpg","md":"medium.jpg"},"work":{"occupation":"Paranormal Investigator"}}"""
        val hero = Gson().fromJson(json, SuperHeroApiModel::class.java).toDomain()
        assertEquals("2", hero.id)
        assertEquals("Abe Sapien", hero.name)
        assertEquals("2-abe-sapien", hero.slug)
        assertEquals("medium.jpg", hero.urlimage)
        assertEquals("Paranormal Investigator", hero.occupation)
    }
}
