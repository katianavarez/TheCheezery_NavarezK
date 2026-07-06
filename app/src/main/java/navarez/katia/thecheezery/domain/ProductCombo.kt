package navarez.katia.thecheezery.domain

data class ProductCombo (
    val id: Int = 0,
    // solo guarda FK
    val productId: Int,
    val comboId: Int
)