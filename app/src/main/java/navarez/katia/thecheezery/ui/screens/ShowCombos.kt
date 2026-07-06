package navarez.katia.thecheezery.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import navarez.katia.thecheezery.domain.Combo
import navarez.katia.thecheezery.ui.theme.Brighter_Pink
import navarez.katia.thecheezery.ui.theme.Pinky
import navarez.katia.thecheezery.viewModel.ComboViewModel

@Composable
fun ShowCombos(viewModel: ComboViewModel, onAddCombo: () -> Unit) {

    LaunchedEffect(Unit) {
        viewModel.getAllCombos()
    }

    Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Combos",
                color = Pinky,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
            Button(
                onClick = onAddCombo,
                colors = ButtonDefaults.buttonColors(containerColor = Brighter_Pink),
                shape = RoundedCornerShape(50)
            ) {
                Text("+ Add combo", color = Color.White)
            }
        }

        LazyColumn(
            modifier = Modifier.padding(top = 12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(viewModel.combosListState) { combo ->
                ComboItem(combo)
            }
        }
    }
}

@Composable
fun ComboItem(combo: Combo) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(combo.name, fontWeight = FontWeight.Bold, fontSize = 16.sp)
            Text("$${combo.price}", color = Pinky, fontWeight = FontWeight.Bold)
        }
    }
}
