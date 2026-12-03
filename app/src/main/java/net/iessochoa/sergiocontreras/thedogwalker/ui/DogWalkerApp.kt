package net.iessochoa.sergiocontreras.thedogwalker.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import net.iessochoa.sergiocontreras.thedogwalker.navigation.DogDetailScreen as DogDetailKey
import net.iessochoa.sergiocontreras.thedogwalker.navigation.DogListScreen as DogListKey
import net.iessochoa.sergiocontreras.thedogwalker.ui.screens.DogDetailScreen
import net.iessochoa.sergiocontreras.thedogwalker.ui.screens.DogListScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogWalkerApp(
    viewModel: DogWalkerViewModel = viewModel()
) {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
    ) { innerPadding ->

        val uiState by viewModel.uiState.collectAsStateWithLifecycle()

        val backStack = rememberNavBackStack(DogListKey)

        val perros = uiState.dogs
        val perro = perros.first { it.id == uiState.selectedDogId }

        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            modifier = Modifier.padding(innerPadding),
            entryProvider = entryProvider {
                entry<DogListKey> {
                    DogListScreen(
                        dogs = perros,
                        onDogClick = {
                            viewModel.onDogClick(it)
                            backStack.add(DogDetailKey)
                        }
                    )
                }
                entry<DogDetailKey> {
                    DogDetailScreen(
                        dog = perro,
                        onToggleStatus = {}
                    )
                }
            }
        )

//        DogListScreen(
//            DogRepository.getAllDogs(),
//            {},
//            modifier = Modifier.fillMaxSize().padding(innerPadding)
//        )

    }
}
