package navarez.katia.thecheezery.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import navarez.katia.thecheezery.R
import androidx.compose.ui.tooling.preview.Preview
import navarez.katia.thecheezery.ui.theme.*

@Composable
fun MenuScreen(
    onHotDrinks: () -> Unit = {},
    onColdDrinks: () -> Unit = {},
    onSalties: () -> Unit = {},
    onSweets: () -> Unit = {},
    onCombos: () -> Unit = {},
    onAddProduct: () -> Unit = {}
) {
    val firstGradient = Brush.verticalGradient(listOf(Brighter_Pink, Pinky))
    val secondGradient = Brush.verticalGradient(listOf(Pinky, Less_Purple))
    val thirdGradient = Brush.verticalGradient(listOf(Less_Purple, Very_purple))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.grupo2),
            contentDescription = "The Cheezery logo cupcake",
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            contentScale = ContentScale.Fit
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                MenuCard("Hot drinks", firstGradient, onHotDrinks)
                MenuCard("Salties", secondGradient, onSalties)
                MenuCard("Combos", thirdGradient, onCombos)
            }

            Column(
                modifier = Modifier
                    .weight(1f)
            ) {
                MenuCard("Cold drinks", firstGradient, onColdDrinks)
                MenuCard("Sweets", secondGradient, onSweets)
                MenuCard("Add new product", thirdGradient, onAddProduct)
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun MenuScreenPreview() {
    TheCheezeryTheme {
        MenuScreen()
    }
}

@Composable
private fun MenuCard(
    label: String,
    gradient: Brush,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp)
            .background(gradient)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = Color.White,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(8.dp)
        )
    }
}
