package net.iessochoa.sergiocontreras.thedogwalker.ui

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import net.iessochoa.sergiocontreras.thedogwalker.R
import net.iessochoa.sergiocontreras.thedogwalker.ui.components.BackButton
import net.iessochoa.sergiocontreras.thedogwalker.navigation.DogDetailScreen as DogDetailKey
import net.iessochoa.sergiocontreras.thedogwalker.navigation.DogListScreen as DogListKey
import net.iessochoa.sergiocontreras.thedogwalker.ui.screens.DogDetailScreen
import net.iessochoa.sergiocontreras.thedogwalker.ui.screens.DogListScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogWalkerApp(
    viewModel: DogWalkerViewModel = viewModel()
) {

    val backStack = rememberNavBackStack(DogListKey)

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val selectedDogId = uiState.selectedDogId ?: -1

    val perros = uiState.dogs
    val perro = perros.first { it.id == uiState.selectedDogId }

    val completeTitle = if (titleFor(backStack.last()) == R.string.dog_detail_screen_title) {
        stringResource(R.string.dog_detail_screen_title, perro.name)
    } else {
        stringResource(titleFor(backStack.last()))
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text(completeTitle) },
                navigationIcon = {
                    if (backStack.size > 1) { // Arriba nunca saca de la app
                        BackButton(onClick = { backStack.removeLastOrNull() })
                    }
                }
            )
        }
    ) { innerPadding ->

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
                            backStack.add(DogDetailKey(
                                selectedDogId
                            ))
                        }
                    )
                }
                entry<DogDetailKey> {
                    DogDetailScreen(
                        dog = perro,
                        onToggleStatus = {
                            viewModel.onToggle(it)
                        }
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

@StringRes
private fun titleFor(key: Any): Int = when (key) {
    DogListKey -> R.string.dog_list_screen_title
    is DogDetailKey -> R.string.dog_detail_screen_title
    else -> R.string.app_name
}
