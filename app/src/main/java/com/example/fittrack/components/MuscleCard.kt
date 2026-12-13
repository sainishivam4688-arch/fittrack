package com.example.fittrack.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape

import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text

import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import com.example.fittrack.model.Muscle


@Composable
fun MuscleCard(
    muscle: Muscle,
    icon: ImageVector,
    onClick: () -> Unit
) {

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                onClick()
            },

        shape = RoundedCornerShape(22.dp),

        colors = CardDefaults.cardColors(
            containerColor =
                MaterialTheme.colorScheme.surface
        )
    ) {

        Row(

            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),

            verticalAlignment =
                Alignment.CenterVertically
        ) {

            // Muscle icon ka card or icons ha esme
            Icon(

                imageVector = icon,

                contentDescription =
                    muscle.name,

                tint =
                    MaterialTheme.colorScheme.primary,

                modifier =
                    Modifier.size(36.dp)
            )

            Spacer(
                modifier =
                    Modifier.size(14.dp)
            )

            // Muscle information ka cards ki
            Column {

                Text(

                    text =
                        muscle.name,

                    style =
                        MaterialTheme.typography.titleMedium
                )

                Spacer(
                    modifier =
                        Modifier.size(4.dp)
                )

                Text(

                    text =
                        muscle.description,

                    style =
                        MaterialTheme.typography.bodySmall,

                    color =
                        MaterialTheme.colorScheme
                            .onSurface
                            .copy(alpha = 0.65f)
                )
            }
        }
    }
}

