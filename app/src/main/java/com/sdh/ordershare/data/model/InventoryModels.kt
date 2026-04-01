package com.sdh.ordershare.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class InventoryListResponse(
    val ok: Boolean,
    val rows: List<InventoryRow> = emptyList(),
    val message: String? = null
)

@Serializable
data class InventoryRow(
    val id: String,
    @SerialName("store_id")
    val storeId: String,
    val name: String,
    @SerialName("base_unit")
    val baseUnit: String,
    @SerialName("safety_stock")
    val safetyStock: Double,
    @SerialName("is_active")
    val isActive: Boolean,
    @SerialName("current_stock")
    val currentStock: Double
)

@Serializable
data class BulkSaveRequest(
    val storeId: String,
    val note: String = "앱 재고 저장",
    val creates: List<BulkCreateItem> = emptyList(),
    val updates: List<BulkUpdateItem> = emptyList(),
    val deactivates: List<BulkDeactivateItem> = emptyList()
)

@Serializable
data class BulkCreateItem(
    val name: String,
    @SerialName("base_unit")
    val baseUnit: String,
    @SerialName("safety_stock")
    val safetyStock: Double,
    @SerialName("current_stock")
    val currentStock: Double,
    @SerialName("is_active")
    val isActive: Boolean = true
)

@Serializable
data class BulkUpdateItem(
    val id: String,
    val name: String,
    @SerialName("base_unit")
    val baseUnit: String,
    @SerialName("safety_stock")
    val safetyStock: Double,
    @SerialName("current_stock")
    val currentStock: Double,
    @SerialName("is_active")
    val isActive: Boolean = true
)

@Serializable
data class BulkDeactivateItem(
    val id: String
)

@Serializable
data class CommonApiResponse(
    val ok: Boolean,
    val message: String? = null
)