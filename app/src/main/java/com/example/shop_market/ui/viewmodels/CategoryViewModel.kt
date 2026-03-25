package com.example.shop_market.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shop_market.data.entities.Category
import com.example.shop_market.data.repository.CategoryRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val repo: CategoryRepository
) : ViewModel() {

    private val _items = MutableStateFlow<List<Category>>(emptyList())
    val categories: StateFlow<List<Category>> = _items

    fun load() {
        viewModelScope.launch {
            repo.getAll().collect { _items.value = it }
        }
    }

    fun insert(c: Category) = viewModelScope.launch { repo.insert(c) }
    fun update(c: Category) = viewModelScope.launch { repo.update(c) }
    fun delete(c: Category) = viewModelScope.launch { repo.delete(c) }
}