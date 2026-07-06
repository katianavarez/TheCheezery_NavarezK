package navarez.katia.thecheezery.domain

data class Product (
    val id: Int = 0,
    val name: String,
    val price: Float,
    val image: String? = null, // Podría ser una URI o el nombre del recurso
    val description: String? = null,
    val type: ProductType = ProductType.HOT_DRINKS
)