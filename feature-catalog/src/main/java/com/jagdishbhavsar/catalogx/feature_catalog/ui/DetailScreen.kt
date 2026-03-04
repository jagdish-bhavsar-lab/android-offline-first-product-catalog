package com.jagdishbhavsar.catalogx.feature_catalog.ui


import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.jagdishbhavsar.catalogx.domain.model.Product

@Composable
fun DetailScreen(product: Product) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        AsyncImage(
            model = product.thumbnail,
            contentDescription = product.title,
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = product.title,
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(text = product.description)

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "$${product.price}",
            style = MaterialTheme.typography.titleMedium
        )
    }
}