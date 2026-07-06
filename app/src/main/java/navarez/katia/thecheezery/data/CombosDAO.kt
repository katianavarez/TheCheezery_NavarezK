package navarez.katia.thecheezery.data

import android.content.ContentValues
import navarez.katia.thecheezery.data.CheezeryContract.CombosEntry
import navarez.katia.thecheezery.data.CheezeryContract.ProductsComboEntry
import navarez.katia.thecheezery.data.CheezeryContract.ProductsEntry
import navarez.katia.thecheezery.domain.Combo
import navarez.katia.thecheezery.domain.Product
import navarez.katia.thecheezery.domain.ProductCombo
import navarez.katia.thecheezery.domain.ProductType

class CombosDAO(private val dbHelper: DatabaseHelper) {

    fun insertCombo(combo: Combo): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(CombosEntry.COLUMN_NAME, combo.name)
            put(CombosEntry.COLUMN_PRICE, combo.price)
        }
        return db.insert(CombosEntry.TABLE_NAME, null, values)
    }

    fun addProductToCombo(productCombo: ProductCombo): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(ProductsComboEntry.COLUMN_PRODUCT_ID, productCombo.productId)
            put(ProductsComboEntry.COLUMN_COMBO_ID, productCombo.comboId)
        }
        return db.insert(ProductsComboEntry.TABLE_NAME, null, values)
    }

    fun getAllCombos(): List<Combo> {
        val db = dbHelper.readableDatabase
        val cursor = db.query(CombosEntry.TABLE_NAME, null, null, null, null, null, null)
        val combos = mutableListOf<Combo>()
        while (cursor.moveToNext()) {
            combos.add(
                Combo(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(CombosEntry.COLUMN_ID)),
                    name = cursor.getString(cursor.getColumnIndexOrThrow(CombosEntry.COLUMN_NAME)),
                    price = cursor.getFloat(cursor.getColumnIndexOrThrow(CombosEntry.COLUMN_PRICE))
                )
            )
        }
        cursor.close()
        return combos
    }

    fun getComboDetails(comboId: Int): List<Product> {
        val db = dbHelper.readableDatabase
        val cursor = db.rawQuery("""
            SELECT p.* FROM ${ProductsEntry.TABLE_NAME} p
            INNER JOIN ${ProductsComboEntry.TABLE_NAME} pc
                ON p.${ProductsEntry.COLUMN_ID} = pc.${ProductsComboEntry.COLUMN_PRODUCT_ID}
            WHERE pc.${ProductsComboEntry.COLUMN_COMBO_ID} = ?
        """.trimIndent(), arrayOf(comboId.toString()))
        val products = mutableListOf<Product>()
        while (cursor.moveToNext()) {
            products.add(
                Product(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_ID)),
                    name = cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_NAME)),
                    price = cursor.getFloat(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_PRICE)),
                    image = cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_IMAGE)),
                    description = cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_DESCRIPTION)),
                    type = ProductType.valueOf(cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_TYPE)))
                )
            )
        }
        cursor.close()
        return products
    }
}
