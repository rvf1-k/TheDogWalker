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
import net.iessochoa.sergiocontreras.thedogwalker.navigation.DogDetailScreen
import net.iessochoa.sergiocontreras.thedogwalker.navigation.DogListScreen
import net.iessochoa.sergiocontreras.thedogwalker.ui.screens.DogDetailScreen
import net.iessochoa.sergiocontreras.thedogwalker.ui.screens.DogListScreen

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DogWalkerApp() {
    Scaffold(
        modifier = Modifier.fillMaxSize(),
    ) { innerPadding ->

        val backStack = rememberNavBackStack(DogListScreen)

        val perros = DogRepository.getAllDogs()
        val perro = perros.first()

        NavDisplay(
            backStack = backStack,
            modifier = Modifier.padding(innerPadding),
            onBack = { backStack.removeLastOrNull() },
            entryProvider = entryProvider {
                entry<DogListScreen> {
                    DogListScreen(
                        dogs = perros,
                        onDogClick = {
                            backStack.add(DogDetailScreen)
                            Log.d("SERGIO", backStack.toString())
                        }
                    )
                }
                entry<DogDetailScreen> {
                    DogDetailScreen(
                        dog = perro,
                        onToggleStatus = { }
                    )
                }
            }
        )
    }
}
