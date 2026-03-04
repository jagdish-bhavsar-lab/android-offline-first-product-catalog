package com.jagdishbhavsar.catalogx

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.jagdishbhavsar.catalogx.ui.theme.CatalogXTheme
import androidx.lifecycle.ViewModelProvider
import androidx.paging.compose.collectAsLazyPagingItems
import com.jagdishbhavsar.catalogx.di.AppContainer
import com.jagdishbhavsar.catalogx.domain.model.Product
import com.jagdishbhavsar.catalogx.feature_catalog.presentation.CatalogViewModel
import com.jagdishbhavsar.catalogx.feature_catalog.presentation.CatalogViewModelFactory
import com.jagdishbhavsar.catalogx.feature_catalog.ui.CatalogScreen
import com.jagdishbhavsar.catalogx.feature_catalog.ui.DetailScreen
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

class MainActivity : ComponentActivity() {

    private lateinit var container: AppContainer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        container = AppContainer(applicationContext)

        val factory = CatalogViewModelFactory(
            container.getProductsUseCase
        )

        val viewModel = ViewModelProvider(this, factory).get(CatalogViewModel::class.java)

        setContent {
            CatalogXTheme {

                val navController = rememberNavController()
                val products = viewModel.products.collectAsLazyPagingItems()

                NavHost(
                    navController = navController,
                    startDestination = "catalog"
                ) {

                    composable("catalog") {
                        CatalogScreen(
                            products = products,
                            onProductClick = { product ->
                                navController.currentBackStackEntry
                                    ?.savedStateHandle
                                    ?.set("product", product)

                                navController.navigate("detail")
                            },
                            onSearchQueryChanged = { query ->
                                viewModel.updateQuery(query)
                            }
                        )
                    }

                    composable("detail") {
                        val product =
                            navController.previousBackStackEntry
                                ?.savedStateHandle
                                ?.get<Product>("product")

                        product?.let {
                            DetailScreen(product = it)
                        }
                    }
                }
            }
        }
    }
}

