package com.sdh.ordershare.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class InventoryItem(
    val id: String,
    @SerialName("store_id")
    val storeId: String,
    val name: String,
    @SerialName("base_unit")
    val baseUnit: String,
    @SerialName("safety_stock")
    val safetyStock: Double,
    @SerialName("is_active")
    val isActive: Boolean
)