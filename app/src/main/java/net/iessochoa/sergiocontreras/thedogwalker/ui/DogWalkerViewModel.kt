package net.iessochoa.sergiocontreras.thedogwalker.ui

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import net.iessochoa.sergiocontreras.thedogwalker.data.DogRepository

class DogWalkerViewModel: ViewModel() {

    private val dogs = DogRepository.getAllDogs()
    private val selectedDog = dogs.first()

    private val _uiState = MutableStateFlow(DogWalkerUiState(
        dogs = dogs,
        selectedDogId = selectedDog.id
    ))

    val uiState: StateFlow<DogWalkerUiState> = _uiState.asStateFlow()

    fun onDogClick(dogId: Int) {
        _uiState.update { currentState ->
            currentState.copy(
                selectedDogId = dogId
            )
        }
    }


}