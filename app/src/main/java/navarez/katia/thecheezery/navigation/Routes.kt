package navarez.katia.thecheezery.navigation

import kotlinx.serialization.Serializable

@Serializable
object WelcomeRoute

@Serializable
object MenuRoute

@Serializable
data class ProductsRoute(val type: String)

@Serializable
object AddProductRoute

@Serializable
object CombosRoute

@Serializable
object AddComboRoute
