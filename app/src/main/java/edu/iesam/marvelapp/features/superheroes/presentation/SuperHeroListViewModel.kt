package edu.iesam.marvelapp.features.superheroes.presentation

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import edu.iesam.marvelapp.features.superheroes.domain.GetSuperHeroesUseCase
import edu.iesam.marvelapp.features.superheroes.domain.SuperHero
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SuperHeroListViewModel(private val getSuperHeroesUseCase: GetSuperHeroesUseCase) : ViewModel() {

    private val _uiState = MutableLiveData<UiState>()
    val uiState: LiveData<UiState> = _uiState

    fun loadSuperHeroes() {
        if (_uiState.value?.isLoading == true) return

        viewModelScope.launch {
            // 1. Mostrar loading antes de simular la espera.
            _uiState.value = UiState(isLoading = true)
            try {
                delay(2000)
                // 2. Consultar datos sin bloquear el hilo principal.
                val superHeroes = withContext(Dispatchers.IO) {
                    getSuperHeroesUseCase.invoke()
                }
                _uiState.value = UiState(superHeroes = superHeroes)
            } catch (exception: CancellationException) {
                throw exception
            } catch (exception: Exception) {
                _uiState.value = UiState(hasError = true)
            }
        }
    }

    data class UiState(
        val isLoading: Boolean = false,
        val hasError: Boolean = false,
        val superHeroes: List<SuperHero>? = null
    )

    companion object {
        fun factory(getSuperHeroesUseCase: GetSuperHeroesUseCase) = viewModelFactory {
            initializer { SuperHeroListViewModel(getSuperHeroesUseCase) }
        }
    }
}
