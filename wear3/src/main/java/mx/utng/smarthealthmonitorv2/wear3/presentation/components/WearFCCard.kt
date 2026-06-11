package mx.utng.smarthealthmonitorv2.wear3.presentation.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.wear.compose.material.Card
import androidx.wear.compose.material.MaterialTheme
import androidx.wear.compose.material.Text

@Composable
fun WearFCCard(
    fc: Int,
    modifier: Modifier = Modifier
) {
    val colorFC = if (fc in 60..100)
        MaterialTheme.colors.primary
    else
        MaterialTheme.colors.error

    Card(
        onClick = { },
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "❤️",
                fontSize = 32.sp
            )
            Text(
                text = "$fc",
                fontSize = 56.sp,
                fontWeight = FontWeight.Bold,
                color = colorFC
            )
            Text(
                text = "bpm",
                fontSize = 18.sp,
                color = MaterialTheme.colors.onSurfaceVariant
            )
        }
    }
}