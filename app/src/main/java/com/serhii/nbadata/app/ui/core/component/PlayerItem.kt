package com.serhii.nbadata.app.ui.core.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.serhii.nbadata.core.domain.model.Player
import com.serhii.nbadata.core.domain.model.Team

@Composable
fun PlayerItem(
    player: Player,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Card(modifier = modifier, onClick = onClick) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(
                text = "${player.firstName} ${player.lastName}",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary
            )
            Text(
                text = player.college,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Gray,
            )
            Text(
                text = "${player.team.name}, ${player.position}",
                style = MaterialTheme.typography.bodyLarge,
            )
        }
    }
}

@Preview
@Composable
fun PlayerItemPreview() {
    PlayerItem(
        player = Player(
            id = 1,
            firstName = "Brian",
            lastName = "Smith",
            college = "NYC",
            country = "USA",
            team = Team(
                id = 1,
                fullName = "New York Doggos",
                name = "NY Doggos",
                abbreviation = "NYD",
                city = "NYC",
                conference = "Conference",
                division = "North"
            ),
            position = "12",
            height = "180",
            weight = "75",
        ),
        onClick = { },
    )
}