package com.jagdishbhavsar.catalogx.feature_catalog.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.jagdishbhavsar.catalogx.domain.usecase.GetProductsUseCase

class CatalogViewModelFactory(
    private val getProductsUseCase: GetProductsUseCase
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return CatalogViewModel(getProductsUseCase) as T
    }
}