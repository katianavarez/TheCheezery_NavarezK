package navarez.katia.thecheezery.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import navarez.katia.thecheezery.R
import navarez.katia.thecheezery.domain.Product
import navarez.katia.thecheezery.domain.ProductType
import navarez.katia.thecheezery.ui.theme.Pinky
import navarez.katia.thecheezery.viewModel.ProductViewModel

@Composable
fun ShowProducts(type: ProductType, viewModel: ProductViewModel) {

    LaunchedEffect(type) {
        viewModel.getProductsByType(type)
    }

    Column {
        Text(
            text = type.displayName,
            color = Pinky,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )
        LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            items(viewModel.filteredProductsState) { product ->
                ProductItem(product)
            }
        }
    }
}

@Composable
fun ProductItem(product: Product) {
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
        Image(painterResource(R.drawable.muffin), contentDescription = "muffin")
        Column(modifier = Modifier.fillMaxWidth(0.7f)) {
            Text("${product.name}")
            Text("${product.description}")
        }
        Text("$${product.price}")
    }
}