package navarez.katia.thecheezery.data.repository

import kotlinx.coroutines.flow.Flow
import navarez.katia.thecheezery.data.database.AppDatabase
import navarez.katia.thecheezery.data.database.entity.ComboEntity
import navarez.katia.thecheezery.data.database.entity.ProductComboEntity
import navarez.katia.thecheezery.data.database.entity.ProductEntity
import navarez.katia.thecheezery.data.database.relation.ComboWithProducts

class CheezeryRepository(private val database: AppDatabase) {

    private val productDao = database.productDao()
    private val comboDao = database.comboDao()
    private val productComboDao = database.productComboDao()

    suspend fun insertProduct(product: ProductEntity): Long {
        return productDao.insertProduct(product)
    }

    fun getAllProducts(): Flow<List<ProductEntity>> {
        return productDao.getAllProducts()
    }

    suspend fun getProductById(id: Int): ProductEntity? {
        return productDao.getProductById(id)
    }

    suspend fun insertCombo(combo: ComboEntity): Long {
        return comboDao.insertCombo(combo)
    }

    fun getAllCombos(): Flow<List<ComboEntity>> {
        return comboDao.getAllCombos()
    }

    suspend fun getComboWithProducts(comboId: Int): ComboWithProducts? {
        return comboDao.getComboWithProducts(comboId)
    }

    suspend fun insertProductCombo(productCombo: ProductComboEntity): Long {
        return productComboDao.insertProductCombo(productCombo)
    }
}
