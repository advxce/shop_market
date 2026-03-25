package com.example.shop_market.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shop_market.data.entities.Product
import com.example.shop_market.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val repo: ProductRepository
) : ViewModel() {

    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products: StateFlow<List<Product>> = _products

    fun load() {
        viewModelScope.launch {
            repo.getAll().collect { _products.value = it }
        }
    }

    fun loadByCategory(categoryId: Int) {
        viewModelScope.launch {
            repo.getByCategory(categoryId).collect { _products.value = it }
        }
    }

    fun insert(product: Product) = viewModelScope.launch { repo.insert(product) }
    fun update(product: Product) = viewModelScope.launch { repo.update(product) }
    fun delete(product: Product) = viewModelScope.launch { repo.delete(product) }
}