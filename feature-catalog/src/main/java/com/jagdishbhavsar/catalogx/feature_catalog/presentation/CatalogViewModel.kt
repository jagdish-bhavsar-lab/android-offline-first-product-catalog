package com.jagdishbhavsar.catalogx.feature_catalog.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.cachedIn
import com.jagdishbhavsar.catalogx.domain.usecase.GetProductsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.flatMapLatest

private val queryFlow = MutableStateFlow<String?>(null)


class CatalogViewModel(
    getProductsUseCase: GetProductsUseCase
) : ViewModel() {

    val products = queryFlow
        .debounce(300)
        .flatMapLatest { query ->
            getProductsUseCase(query, null)
        }
        .cachedIn(viewModelScope)

    fun updateQuery(query: String) {
        queryFlow.value = query.ifBlank { null }
    }
}