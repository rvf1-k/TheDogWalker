package net.iessochoa.sergiocontreras.thedogwalker.ui

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import net.iessochoa.sergiocontreras.thedogwalker.data.DogRepository
import net.iessochoa.sergiocontreras.thedogwalker.model.Dog
import net.iessochoa.sergiocontreras.thedogwalker.navigation.DogDetailScreen
import net.iessochoa.sergiocontreras.thedogwalker.navigation.DogListScreen
import net.iessochoa.sergiocontreras.thedogwalker.ui.screens.DogDetailScreen
import net.iessochoa.sergiocontreras.thedogwalker.ui.screens.DogListScreen
import java.util.Map.entry

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogWalkerApp() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
    ) { innerPadding ->

        val backStack = rememberNavBackStack(DogListScreen)

        val perros = DogRepository.getAllDogs()

        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            modifier = Modifier.padding(innerPadding),
            entryProvider = entryProvider {
                entry<DogListScreen> {
                    DogListScreen(
                        dogs = perros,
                        onDogClick = { }
                    )
                }
                entry<DogDetailScreen> {
                    DogDetailScreen()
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
