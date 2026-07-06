package navarez.katia.thecheezery.data

import android.content.ContentValues
import android.database.Cursor
import navarez.katia.thecheezery.data.CheezeryContract.ProductsEntry
import navarez.katia.thecheezery.domain.Product
import navarez.katia.thecheezery.domain.ProductType

class ProductsDAO(private val dbHelper: DatabaseHelper) {

    fun insertProduct(product: Product): Long {
        val db = dbHelper.writableDatabase
        val values = ContentValues().apply {
            put(ProductsEntry.COLUMN_NAME, product.name)
            put(ProductsEntry.COLUMN_PRICE, product.price)
            put(ProductsEntry.COLUMN_IMAGE, product.image)
            put(ProductsEntry.COLUMN_DESCRIPTION, product.description)
            put(ProductsEntry.COLUMN_TYPE, product.type.name)
        }
        return db.insert(ProductsEntry.TABLE_NAME, null, values)
    }

    fun getAllProducts(): List<Product> {
        val db = dbHelper.readableDatabase
        val cursor = db.query(ProductsEntry.TABLE_NAME, null, null, null, null, null, null)
        val products = mutableListOf<Product>()
        while (cursor.moveToNext()) { products.add(cursorToProduct(cursor)) }
        cursor.close()
        return products
    }

    fun getProductsByType(type: ProductType): List<Product> {
        val db = dbHelper.readableDatabase
        val cursor = db.query(
            ProductsEntry.TABLE_NAME,
            null,
            "${ProductsEntry.COLUMN_TYPE} = ?",
            arrayOf(type.name),
            null, null, null
        )
        val products = mutableListOf<Product>()
        while (cursor.moveToNext()) { products.add(cursorToProduct(cursor)) }
        cursor.close()
        return products
    }

    private fun cursorToProduct(cursor: Cursor): Product {
        return Product(
            id = cursor.getInt(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_ID)),
            name = cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_NAME)),
            price = cursor.getFloat(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_PRICE)),
            image = cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_IMAGE)),
            description = cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_DESCRIPTION)),
            type = ProductType.valueOf(cursor.getString(cursor.getColumnIndexOrThrow(ProductsEntry.COLUMN_TYPE)))
        )
    }
}
