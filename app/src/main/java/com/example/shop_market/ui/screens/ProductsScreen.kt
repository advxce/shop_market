package com.example.shop_market.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import com.example.shop_market.data.entities.Category
import com.example.shop_market.data.entities.Product
import com.example.shop_market.data.repository.CategoryRepository
import com.example.shop_market.data.repository.ProductRepository
import com.example.shop_market.ui.viewmodels.CategoryViewModel
import com.example.shop_market.ui.viewmodels.ProductViewModel
import java.util.*

@Composable
fun ProductsScreen(
    nav: NavHostController,
    productRepository: ProductRepository,
    categoryRepository: CategoryRepository
) {
    val productVm: ProductViewModel = viewModel(
        factory = ProductViewModelFactory(productRepository)
    )

    val categoryVm: CategoryViewModel = viewModel(
        factory = CategoryViewModelFactory(categoryRepository)
    )

    var showDialog by remember { mutableStateOf(false) }
    var editItem by remember { mutableStateOf<Product?>(null) }

    LaunchedEffect(Unit) {
        productVm.load()
        categoryVm.load()
    }

    val products by productVm.products.collectAsState()
    val categories by categoryVm.categories.collectAsState()

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Заголовок
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Управление товарами",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
                Text(
                    text = "Всего товаров: ${products.size}",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Кнопка добавления
        Button(
            onClick = {
                editItem = null
                showDialog = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Icon(
                imageVector = androidx.compose.material.icons.Icons.Default.Add,
                contentDescription = "Добавить"
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Добавить товар")
        }

        // Список товаров
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(products.size) { i ->
                val p = products[i]
                val category = categories.find { it.category_id == p.category_id }

                Card(
                    Modifier
                        .fillMaxWidth()
                        .clickable {
                            editItem = p
                            showDialog = true
                        }
                ) {
                    Column(Modifier.padding(16.dp)) {
                        Text(
                            text = p.name,
                            style = MaterialTheme.typography.titleMedium
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = p.description,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Цена: ${p.price} руб.",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = "Категория: ${category?.name ?: "Неизвестно"}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }
                }
            }
        }
    }

    if (showDialog) {
        ProductDialog(
            product = editItem,
            categories = categories,
            onDismiss = { showDialog = false },
            onConfirm = {
                if (editItem == null) productVm.insert(it) else productVm.update(it)
                showDialog = false
            },
            onDelete = {
                editItem?.let { productVm.delete(it) }
                showDialog = false
            }
        )
    }
}

@Composable
fun ProductDialog(
    product: Product?,
    categories: List<Category>,
    onDismiss: () -> Unit,
    onConfirm: (Product) -> Unit,
    onDelete: () -> Unit
) {
    var name by remember { mutableStateOf(product?.name ?: "") }
    var desc by remember { mutableStateOf(product?.description ?: "") }
    var price by remember { mutableStateOf(product?.price?.toString() ?: "") }
    var selectedCategoryId by remember { mutableStateOf(product?.category_id ?: 0) }
    var showCategorySelector by remember { mutableStateOf(false) }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp)
            ) {
                Text(
                    text = if (product == null) "Добавить товар" else "Редактировать товар",
                    style = MaterialTheme.typography.titleLarge
                )

                Spacer(Modifier.height(16.dp))

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Название товара") },
                    placeholder = { Text("Введите название") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = desc,
                    onValueChange = { desc = it },
                    label = { Text("Описание") },
                    placeholder = { Text("Введите описание") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 2
                )

                Spacer(Modifier.height(12.dp))

                OutlinedTextField(
                    value = price,
                    onValueChange = { price = it },
                    label = { Text("Цена") },
                    placeholder = { Text("Введите цену") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(Modifier.height(12.dp))

                // Выбор категории
                OutlinedTextField(
                    value = categories.find { it.category_id == selectedCategoryId }?.name ?: "",
                    onValueChange = {},
                    label = { Text("Категория") },
                    placeholder = { Text("Выберите категорию") },
                    modifier = Modifier.fillMaxWidth(),
                    readOnly = true,
                    trailingIcon = {
                        IconButton(onClick = { showCategorySelector = true }) {
                            Icon(
                                imageVector = androidx.compose.material.icons.Icons.Default.ArrowDropDown,
                                contentDescription = "Выбрать категорию"
                            )
                        }
                    }
                )

                Spacer(Modifier.height(20.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {
                            val priceValue = price.toDoubleOrNull() ?: 0.0
                            onConfirm(
                                Product(
                                    product_id = product?.product_id ?: 0,
                                    name = name,
                                    description = desc,
                                    price = priceValue,
                                    category_id = selectedCategoryId
                                )
                            )
                        },
                        modifier = Modifier.weight(1f),
                        enabled = name.isNotBlank() &&
                                price.isNotBlank() &&
                                selectedCategoryId != 0
                    ) {
                        Text(if (product == null) "Создать" else "Сохранить")
                    }

                    if (product != null) {
                        OutlinedButton(
                            onClick = onDelete,
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.outlinedButtonColors(
                                contentColor = MaterialTheme.colorScheme.error
                            )
                        ) {
                            Text("Удалить")
                        }
                    }
                }

                // Сообщения об ошибках
                if (name.isBlank()) {
                    Text(
                        text = "Название товара обязательно",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
                if (selectedCategoryId == 0 && name.isNotBlank()) {
                    Text(
                        text = "Выберите категорию",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }

    // Диалог выбора категории
    if (showCategorySelector) {
        AlertDialog(
            onDismissRequest = { showCategorySelector = false },
            title = { Text("Выберите категорию") },
            text = {
                Column {
                    categories.forEach { category ->
                        TextButton(
                            onClick = {
                                selectedCategoryId = category.category_id
                                showCategorySelector = false
                            },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = category.name,
                                modifier = Modifier.fillMaxWidth(),
                                textAlign = androidx.compose.ui.text.style.TextAlign.Start
                            )
                        }
                        Divider()
                    }

                    if (categories.isEmpty()) {
                        Text(
                            text = "Нет доступных категорий. Сначала создайте категорию в разделе \"Категории\".",
                            modifier = Modifier.padding(16.dp),
                            color = MaterialTheme.colorScheme.error
                        )
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = { showCategorySelector = false }) {
                    Text("Отмена")
                }
            }
        )
    }
}