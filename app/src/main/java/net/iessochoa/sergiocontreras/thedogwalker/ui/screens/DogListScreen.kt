package net.iessochoa.sergiocontreras.thedogwalker.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import net.iessochoa.sergiocontreras.thedogwalker.data.DogRepository
import net.iessochoa.sergiocontreras.thedogwalker.model.Dog
import net.iessochoa.sergiocontreras.thedogwalker.ui.components.DogCard
import net.iessochoa.sergiocontreras.thedogwalker.ui.theme.TheDogWalkerTheme

@Composable
fun DogListScreen(
    dogs: List<Dog>,
    //! el onDogClick no lo dará en el examen(Solo pistas)
    onDogClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(contentPadding = PaddingValues(16.dp), modifier = modifier) {
        items(dogs) { dog ->
            DogCard(
                dog = dog,
                onDogClick = {onDogClick(dog.id)}
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DogCardPreview() {
    val perros = DogRepository.getAllDogs()
    TheDogWalkerTheme() {
        DogListScreen(
            dogs = perros,
            onDogClick = {}
        )
    }
}