package net.iessochoa.sergiocontreras.thedogwalker.ui

import android.util.Log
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

    fun onDogClick(dogId: Int){
        _uiState.update { currentstate->
            currentstate.copy(
                selectedDogId = dogId
            )
        }
    }

    fun onToggle(iconoPulsado: String) {
        //WALK, PEE, POO



        _uiState.update { currentState ->

            val selectedDog = currentState.dogs.first{it.id == currentState.selectedDogId}
            val newDogs = currentState.dogs.map {
                //Para el perro selecionado, si el icono es walk cambio su estado walk,.. etc
                if (it == selectedDog) {
                    when (iconoPulsado) {
                        "walk" -> {
                            it.copy(
                                isWalked = !it.isWalked
                            )
                        }
                        "pee" -> {
                            it.copy(
                                hasPeed = !it.hasPeed
                            )
                        }
                        "poo" -> {
                            it.copy(
                                hasPooped = !it.hasPooped
                            )
                        }
                        else -> it
                    }
                } else  {
                    //si no se devuelve tal cual
                    it
                }
            }

            currentState.copy(dogs = newDogs)
        }

        Log.d("RVF1", iconoPulsado)
    }
}