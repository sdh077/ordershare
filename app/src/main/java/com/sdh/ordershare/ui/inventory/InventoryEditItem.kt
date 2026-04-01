package com.sdh.ordershare.ui.inventory

data class InventoryEditItem(
    val id: String,
    val storeId: String,
    val name: String,
    val baseUnit: String,
    val safetyStock: Double,
    val currentStock: Double,
    val quantityInput: String = "",
    val isActive: Boolean = true
)