package navarez.katia.thecheezery.viewModel

import android.content.Context
import android.widget.Toast
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import navarez.katia.thecheezery.data.CombosDAO
import navarez.katia.thecheezery.domain.Combo
import navarez.katia.thecheezery.domain.Product
import navarez.katia.thecheezery.domain.ProductCombo

class ComboViewModel(private val dao: CombosDAO, private val context: Context) : ViewModel() {

    var combosListState by mutableStateOf(listOf<Combo>())
    var comboDetailsState by mutableStateOf(listOf<Product>())

    init {
        getAllCombos()
    }

    fun saveCombo(combo: Combo, selectedProducts: List<Product>) {
        val comboId = dao.insertCombo(combo)
        if (comboId != -1L) {
            selectedProducts.forEach { product ->
                dao.addProductToCombo(ProductCombo(productId = product.id, comboId = comboId.toInt()))
            }
            Toast.makeText(context, "Combo guardado", Toast.LENGTH_SHORT).show()
            getAllCombos()
        } else {
            Toast.makeText(context, "Error al guardar el combo", Toast.LENGTH_SHORT).show()
        }
    }

    fun getAllCombos() {
        combosListState = dao.getAllCombos()
    }

    fun getComboDetails(comboId: Int) {
        comboDetailsState = dao.getComboDetails(comboId)
    }
}
