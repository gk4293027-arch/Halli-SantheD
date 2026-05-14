package com.hallisanthe.digital.database

import androidx.lifecycle.LiveData
import com.hallisanthe.digital.model.Product

class ProductRepository(private val productDao: ProductDao) {

    val allProducts: LiveData<List<Product>> = productDao.getAllProducts()
    val allCategories: LiveData<List<String>> = productDao.getAllCategories()
    val productCount: LiveData<Int> = productDao.getProductCount()

    fun getProductsByCategory(category: String): LiveData<List<Product>> {
        return productDao.getProductsByCategory(category)
    }

    fun searchProducts(query: String): LiveData<List<Product>> {
        return productDao.searchProducts(query)
    }

    suspend fun insert(product: Product): Long {
        return productDao.insertProduct(product)
    }

    suspend fun update(product: Product) {
        productDao.updateProduct(product)
    }

    suspend fun delete(product: Product) {
        productDao.deleteProduct(product)
    }

    suspend fun getProductById(id: Long): Product? {
        return productDao.getProductById(id)
    }
}
