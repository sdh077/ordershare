package com.sdh.ordershare.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class InventorySnapshot(
    val id: String,
    @SerialName("store_id")
    val storeId: String,
    @SerialName("inventory_item_id")
    val inventoryItemId: String,
    @SerialName("snapshot_at")
    val snapshotAt: String,
    val quantity: Double,
    val unit: String,
    val note: String? = null,
    @SerialName("created_at")
    val createdAt: String? = null,
    @SerialName("updated_at")
    val updatedAt: String? = null
)

@Serializable
data class InventoryItemSimple(
    val id: String,
    val name: String
)