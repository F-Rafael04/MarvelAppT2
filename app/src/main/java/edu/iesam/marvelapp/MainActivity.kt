package edu.iesam.marvelapp

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import edu.iesam.marvelapp.core.cache.AppCacheTTL
import edu.iesam.marvelapp.core.serialization.GsonJsonSerializer
import edu.iesam.marvelapp.core.time.LocalAppTime
import edu.iesam.marvelapp.features.superheroes.data.SuperHeroDataRepository
import edu.iesam.marvelapp.features.superheroes.data.local.xml.SuperHeroXmlLocalDataSource
import edu.iesam.marvelapp.features.superheroes.data.remote.SuperHeroApiRemoteDataSource
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperHeroesUseCase
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import edu.iesam.marvelapp.features.superheroes.presentation.SuperHeroListViewModel
import edu.iesam.marvelapp.features.superheroes.presentation.adapter.SuperHeroAdapter

class MainActivity : AppCompatActivity() {

    private val viewModel: SuperHeroListViewModel by viewModels {
        SuperHeroListViewModel.factory(
            GetSuperHeroesUseCase(
                SuperHeroDataRepository(
                    SuperHeroXmlLocalDataSource(
                        applicationContext,
                        GsonJsonSerializer.create(),
                        AppCacheTTL(applicationContext, LocalAppTime())
                    ),
                    SuperHeroApiRemoteDataSource()
                )
            )
        )
    }

    private val adapterSuperHero = SuperHeroAdapter()
    private lateinit var rvSuperHeroes: RecyclerView
    private lateinit var loading: View
    private lateinit var errorView: View
    private lateinit var emptyView: View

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

        if (viewModel.uiState.value == null) {
            viewModel.loadSuperHeroes()
        }
    }

    private fun initView() {
        rvSuperHeroes = findViewById(R.id.supoerhero_list)
        rvSuperHeroes.layoutManager = LinearLayoutManager(this)
        rvSuperHeroes.adapter = adapterSuperHero
        loading = findViewById(R.id.loading)
        errorView = findViewById(R.id.error_view)
        emptyView = findViewById(R.id.empty_view)
    }

    private fun initObserver() {
        viewModel.uiState.observe(this) { uiState ->
            bind(uiState)
        }
    }

    private fun bind(uiState: SuperHeroListViewModel.UiState) {
        renderLoading(uiState.isLoading)
        renderError(uiState.hasError)

        val superHeroes = uiState.superHeroes
        val showResult = !uiState.isLoading && !uiState.hasError && superHeroes != null
        renderEmptySuperHeroList(showResult && superHeroes.isNullOrEmpty())
        renderSuperHeroList(if (showResult) superHeroes.orEmpty() else emptyList())
    }

    private fun renderLoading(isLoading: Boolean) {
        loading.isVisible = isLoading
    }

    private fun renderError(hasError: Boolean) {
        errorView.isVisible = hasError
    }

    private fun renderEmptySuperHeroList(isEmpty: Boolean) {
        emptyView.isVisible = isEmpty
    }

    private fun renderSuperHeroList(superHeroes: List<SuperHero>) {
        rvSuperHeroes.isVisible = superHeroes.isNotEmpty()
        adapterSuperHero.submitList(superHeroes)
    }
}
