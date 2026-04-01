package com.sdh.ordershare.ui.snapshot

data class SnapshotRowUiModel(
    val id: String,
    val itemName: String,
    val quantity: Double,
    val unit: String,
    val note: String?,
    val snapshotAt: String
)

data class SnapshotDateSection(
    val date: String,
    val rows: List<SnapshotRowUiModel>
)

data class SnapshotUiState(
    val sections: List<SnapshotDateSection> = emptyList(),
    val isLoading: Boolean = false,
    val message: String? = null
)