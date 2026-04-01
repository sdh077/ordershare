package com.sdh.ordershare.ui.snapshot

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sdh.ordershare.data.repository.InventorySnapshotRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SnapshotViewModel(
    private val repository: InventorySnapshotRepository = InventorySnapshotRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(SnapshotUiState())
    val uiState: StateFlow<SnapshotUiState> = _uiState.asStateFlow()

    fun load(storeId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                message = null
            )

            try {
                val items = repository.getInventoryItems(storeId).getOrThrow()
                val itemNameMap = items.associate { it.id to it.name }

                val snapshots = repository.getSnapshots(storeId).getOrThrow()

                val rows = snapshots.map { snapshot ->
                    SnapshotRowUiModel(
                        id = snapshot.id,
                        itemName = itemNameMap[snapshot.inventoryItemId] ?: "알 수 없는 품목",
                        quantity = snapshot.quantity,
                        unit = snapshot.unit,
                        note = snapshot.note,
                        snapshotAt = snapshot.snapshotAt
                    )
                }

                val sections = rows
                    .groupBy { extractDate(it.snapshotAt) }
                    .toList()
                    .sortedByDescending { it.first }
                    .map { (date, dateRows) ->
                        SnapshotDateSection(
                            date = date,
                            rows = dateRows.sortedByDescending { it.snapshotAt }
                        )
                    }

                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    sections = sections
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    message = e.message ?: "스냅샷 조회 실패"
                )
            }
        }
    }

    fun clearMessage() {
        _uiState.value = _uiState.value.copy(message = null)
    }

    private fun extractDate(dateTime: String): String {
        return if (dateTime.length >= 10) {
            dateTime.substring(0, 10)
        } else {
            dateTime
        }
    }
}