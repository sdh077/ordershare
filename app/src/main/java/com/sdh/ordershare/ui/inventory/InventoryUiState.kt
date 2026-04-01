package com.sdh.ordershare.ui.inventory

data class InventoryUiState(
    val items: List<InventoryEditItem> = emptyList(),
    val isLoading: Boolean = false,
    val isSaving: Boolean = false,
    val message: String? = null
)