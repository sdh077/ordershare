package com.sdh.ordershare.data.model

data class InventoryEditItem(
    val id: String,
    val storeId: String,
    val name: String,
    val baseUnit: String,
    val safetyStock: Double,
    val quantityInput: String = ""
)