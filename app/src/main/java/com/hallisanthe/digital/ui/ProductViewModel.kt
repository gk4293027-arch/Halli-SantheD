package com.hallisanthe.digital.ui

import androidx.lifecycle.*
import com.hallisanthe.digital.database.ProductRepository
import com.hallisanthe.digital.model.Product
import kotlinx.coroutines.launch

class ProductViewModel(private val repository: ProductRepository) : ViewModel() {

    val allProducts: LiveData<List<Product>> = repository.allProducts
    val allCategories: LiveData<List<String>> = repository.allCategories
    val productCount: LiveData<Int> = repository.productCount

    fun getProductsByCategory(category: String): LiveData<List<Product>> {
        return repository.getProductsByCategory(category)
    }

    fun searchProducts(query: String): LiveData<List<Product>> {
        return repository.searchProducts(query)
    }

    fun insertProduct(product: Product) = viewModelScope.launch {
        repository.insert(product)
    }

    fun deleteProduct(product: Product) = viewModelScope.launch {
        repository.delete(product)
    }

    suspend fun getProductById(id: Long): Product? {
        return repository.getProductById(id)
    }
}

class ProductViewModelFactory(private val repository: ProductRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProductViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProductViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
