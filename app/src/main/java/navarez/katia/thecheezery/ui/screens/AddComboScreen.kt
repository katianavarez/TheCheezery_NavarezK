package navarez.katia.thecheezery.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import navarez.katia.thecheezery.domain.Combo
import navarez.katia.thecheezery.ui.theme.Pinky
import navarez.katia.thecheezery.viewModel.ComboViewModel
import navarez.katia.thecheezery.viewModel.ProductViewModel

@Composable
fun AddComboScreen(comboViewModel: ComboViewModel, productViewModel: ProductViewModel) {

    LaunchedEffect(Unit) {
        productViewModel.getAllProducts()
    }

    var comboName by remember { mutableStateOf("") }
    var comboPrice by remember { mutableStateOf("") }
    var selectedProductIds by remember { mutableStateOf(setOf<Int>()) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "Add new combo",
            color = Pinky,
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(Modifier.height(24.dp))

        OutlinedTextField(
            value = comboName,
            onValueChange = { comboName = it },
            label = { Text("Combo name") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = comboPrice,
            onValueChange = { comboPrice = it },
            label = { Text("Price") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Select products:",
            fontWeight = FontWeight.SemiBold,
            fontSize = 16.sp
        )

        Spacer(Modifier.height(8.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(productViewModel.productsListState) { product ->
                val isSelected = product.id in selectedProductIds
                Row(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = isSelected,
                        onCheckedChange = { checked ->
                            selectedProductIds = if (checked)
                                selectedProductIds + product.id
                            else
                                selectedProductIds - product.id
                        },
                        colors = CheckboxDefaults.colors(checkedColor = Pinky)
                    )
                    Column {
                        Text(product.name, fontWeight = FontWeight.Medium)
                        Text(product.type.displayName, fontSize = 12.sp, color = androidx.compose.ui.graphics.Color.Gray)
                    }
                }
            }
        }

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                val selected = productViewModel.productsListState.filter { it.id in selectedProductIds }
                comboViewModel.saveCombo(
                    Combo(name = comboName, price = comboPrice.toFloatOrNull() ?: 0f),
                    selected
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Save combo")
        }
    }
}
