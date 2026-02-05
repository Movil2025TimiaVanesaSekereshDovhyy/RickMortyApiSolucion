package net.iessochoa.sergiocontreras.rickandmortyapi.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import net.iessochoa.sergiocontreras.rickandmortyapi.network.RickAndMortyCharacterDto

@Composable
fun CharacterCard(
    character: RickAndMortyCharacterDto,
    modifier: Modifier = Modifier
) {
    Card(modifier = modifier) {
        Column(modifier = Modifier.padding(16.dp)) {

            AsyncImage(
                model = character.imageUrl,
                contentDescription = character.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
            )

            Spacer(modifier = Modifier.padding(8.dp))

            Text(text = character.name)
            Text(text = character.status)
            Text(text = character.species)
        }
    }
}

/**
@Composable
fun CharacterCard(
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
    ) {
        Text(text = "Character")

    }


}

@Preview(showBackground = true)
@Composable
fun CharacterCardPreview() {
    CharacterCard()
}
 */