package com.jagdishbhavsar.catalogx.feature_catalog.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.itemKey
import com.jagdishbhavsar.catalogx.domain.model.Product
import com.jagdishbhavsar.catalogx.feature_catalog.ErrorItem
import retrofit2.HttpException
import java.io.IOException

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(
    products: LazyPagingItems<Product>,
    onProductClick: (Product) -> Unit,
    onSearchQueryChanged: (String) -> Unit
) {
    val isRefreshing = products.loadState.refresh is LoadState.Loading
    val pullToRefreshState = rememberPullToRefreshState()
    var searchText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("CatalogX") }
            )
        }
    ) { padding ->

        PullToRefreshBox(
            isRefreshing = isRefreshing,
            onRefresh = { products.refresh() },
            state = pullToRefreshState,
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                // 1. Search bar
                item {
                    OutlinedTextField(
                        value = searchText,
                        onValueChange = {
                            searchText = it
                            onSearchQueryChanged(it)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        label = { Text("Search products") }
                    )
                }

                // 2. Refresh error
                if (products.loadState.refresh is LoadState.Error) {
                    val error = products.loadState.refresh as LoadState.Error
                    val message = when (error.error) {
                        is IOException -> "You're offline. Please check your internet connection."
                        is HttpException -> "Server error. Please try again."
                        else -> "Unexpected error occurred."
                    }
                    item {
                        ErrorItem(
                            message = message,
                            onRetry = { products.retry() }
                        )
                    }
                }

                // 3. Product items
                items(
                    count = products.itemCount,
                    key = products.itemKey { it.id }
                ) { index ->
                    val product = products[index]
                    product?.let {
                        ProductItem(
                            product = it,
                            onClick = { selectedProduct ->
                                onProductClick(selectedProduct)
                            }
                        )
                    }
                }

                // 4. Append loading
                if (products.loadState.append is LoadState.Loading) {
                    item {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                }

                // 5. Append error
                if (products.loadState.append is LoadState.Error) {
                    val error = products.loadState.append as LoadState.Error
                    val message = when (error.error) {
                        is IOException -> "You're offline. Please check your internet connection."
                        is HttpException -> "Server error. Please try again."
                        else -> "Unexpected error occurred."
                    }
                    item {
                        ErrorItem(
                            message = message,
                            onRetry = { products.retry() }
                        )
                    }
                }
            }
        }
    }
}