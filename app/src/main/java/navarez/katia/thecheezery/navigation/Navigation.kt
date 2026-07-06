package navarez.katia.thecheezery.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import navarez.katia.thecheezery.data.CombosDAO
import navarez.katia.thecheezery.data.DatabaseHelper
import navarez.katia.thecheezery.data.ProductsDAO
import navarez.katia.thecheezery.domain.ProductType
import navarez.katia.thecheezery.ui.screens.AddComboScreen
import navarez.katia.thecheezery.ui.screens.AddProductScreen
import navarez.katia.thecheezery.ui.screens.MenuScreen
import navarez.katia.thecheezery.ui.screens.ShowCombos
import navarez.katia.thecheezery.ui.screens.ShowProducts
import navarez.katia.thecheezery.ui.screens.WelcomeScreen
import navarez.katia.thecheezery.viewModel.ComboViewModel
import navarez.katia.thecheezery.viewModel.ProductViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val context = LocalContext.current

    val productViewModel: ProductViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                @Suppress("UNCHECKED_CAST")
                return ProductViewModel(ProductsDAO(DatabaseHelper(context)), context) as T
            }
        }
    )

    val comboViewModel: ComboViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                @Suppress("UNCHECKED_CAST")
                return ComboViewModel(CombosDAO(DatabaseHelper(context)), context) as T
            }
        }
    )

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = WelcomeRoute,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable<WelcomeRoute> {
                WelcomeScreen(onGetStarted = { navController.navigate(MenuRoute) })
            }
            composable<MenuRoute> {
                MenuScreen(
                    onHotDrinks = { navController.navigate(ProductsRoute(ProductType.HOT_DRINKS.name)) },
                    onColdDrinks = { navController.navigate(ProductsRoute(ProductType.COLD_DRINKS.name)) },
                    onSalties = { navController.navigate(ProductsRoute(ProductType.SALTIES.name)) },
                    onSweets = { navController.navigate(ProductsRoute(ProductType.SWEETS.name)) },
                    onCombos = { navController.navigate(CombosRoute) },
                    onAddProduct = { navController.navigate(AddProductRoute) }
                )
            }
            composable<ProductsRoute> { backStackEntry ->
                val route: ProductsRoute = backStackEntry.toRoute()
                val type = ProductType.valueOf(route.type)
                ShowProducts(type = type, viewModel = productViewModel)
            }
            composable<AddProductRoute> {
                AddProductScreen(viewModel = productViewModel)
            }
            composable<CombosRoute> {
                ShowCombos(
                    viewModel = comboViewModel,
                    onAddCombo = { navController.navigate(AddComboRoute) }
                )
            }
            composable<AddComboRoute> {
                AddComboScreen(
                    comboViewModel = comboViewModel,
                    productViewModel = productViewModel
                )
            }
        }
    }
}
