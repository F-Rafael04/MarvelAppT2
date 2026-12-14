package edu.iesam.marvelapp

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import edu.iesam.marvelapp.core.cache.AppCacheTTL
import edu.iesam.marvelapp.core.serialization.KotlinJsonSerializer
import edu.iesam.marvelapp.core.time.LocalAppTime
import edu.iesam.marvelapp.features.superheroes.data.SuperHeroDataRepository
import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperHeroesUseCase
import edu.iesam.marvelapp.features.superheroes.presentation.SuperHeroListViewModel
import edu.iesam.marvelapp.features.superheroes.presentation.adapter.SuperHeroAdapter

class MainActivity : AppCompatActivity() {

    private val viewModel: SuperHeroListViewModel by viewModels {
        SuperHeroListViewModel.factory(
            GetSuperHeroesUseCase(
                SuperHeroDataRepository(
                    SuperHeroXmlLocalDataSource(
                        applicationContext,
                        KotlinJsonSerializer.create(),
                        AppCacheTTL(applicationContext, LocalAppTime())
                    )
                )
            )
        )
    }

    private val adapterSuperHero = SuperHeroAdapter()
    private lateinit var rvSuperHeroes: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )
            insets
        }

        initView()
        initObserver()

        Log.d("MainActivity", "OnCreate")

        viewModel.loadSuperHeroes()
    }

    private fun initView() {
        rvSuperHeroes = findViewById(R.id.supoerhero_list)
        rvSuperHeroes.layoutManager = LinearLayoutManager(this)
        rvSuperHeroes.adapter = adapterSuperHero
    }

    private fun initObserver() {
        viewModel.uiState.observe(this) { uiState ->
            Log.d("MainActivity", uiState.isLoading.toString())
            bind(uiState)
        }
    }

    private fun bind(uiState: SuperHeroListViewModel.UiState) {

        if (uiState.isLoading) {
            // show loading
        } else {
            // hide loading
        }

        if (uiState.hasError) {
            // show error view
        } else {
            // hide error view
        }

        uiState.superHeroes?.let { superHeroes ->

            if (superHeroes.isEmpty()) {
                // Mostrar pantalla de listado vacío
            }

            adapterSuperHero.submitList(superHeroes)
        }
    }
}