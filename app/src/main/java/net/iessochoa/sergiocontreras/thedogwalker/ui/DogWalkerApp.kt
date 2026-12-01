package net.iessochoa.sergiocontreras.thedogwalker.ui

import android.util.Log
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
import net.iessochoa.sergiocontreras.thedogwalker.navigation.DogDetailScreen as DogDetailKey
import net.iessochoa.sergiocontreras.thedogwalker.navigation.DogListScreen as DogListKey
import net.iessochoa.sergiocontreras.thedogwalker.ui.screens.DogDetailScreen
import net.iessochoa.sergiocontreras.thedogwalker.ui.screens.DogListScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogWalkerApp() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
    ) { innerPadding ->

        val backStack = rememberNavBackStack(DogListKey)

        val perros = DogRepository.getAllDogs()
        val perro = DogRepository.getAllDogs().first()

        NavDisplay(
            backStack = backStack,
            onBack = { backStack.removeLastOrNull() },
            modifier = Modifier.padding(innerPadding),
            entryProvider = entryProvider {
                entry<DogListKey> {
                    DogListScreen(
                        dogs = perros,
                        onDogClick = {
                            backStack.add(DogDetailKey)
                            Log.d("RVF1", backStack.toString())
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
