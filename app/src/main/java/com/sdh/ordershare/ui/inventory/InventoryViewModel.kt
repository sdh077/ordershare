package com.sdh.ordershare.ui.inventory

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sdh.ordershare.data.model.BulkSaveRequest
import com.sdh.ordershare.data.model.BulkUpdateItem
import com.sdh.ordershare.data.repository.InventoryRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class InventoryViewModel(
    private val repository: InventoryRepository = InventoryRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(InventoryUiState())
    val uiState: StateFlow<InventoryUiState> = _uiState.asStateFlow()

    private var currentStoreId: String? = null

    fun load(storeId: String) {
        currentStoreId = storeId

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                message = null
            )

            repository.getInventoryList(storeId)
                .onSuccess { response ->
                    if (!response.ok) {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            message = response.message ?: "재고 조회 실패"
                        )
                        return@onSuccess
                    }

                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        items = response.rows.map { row ->
                            InventoryEditItem(
                                id = row.id,
                                storeId = row.storeId,
                                name = row.name,
                                baseUnit = row.baseUnit,
                                safetyStock = row.safetyStock,
                                currentStock = row.currentStock,
                                quantityInput = formatQty(row.currentStock),
                                isActive = row.isActive
                            )
                        }
                    )
                }
                .onFailure { throwable ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        message = throwable.message ?: "재고 조회 실패"
                    )
                }
        }
    }

    fun updateQty(id: String, value: String) {
        _uiState.value = _uiState.value.copy(
            items = _uiState.value.items.map { item ->
                if (item.id == id) {
                    item.copy(quantityInput = value)
                } else {
                    item
                }
            }
        )
    }

    fun saveBulk(note: String = "앱 재고 저장") {
        val storeId = currentStoreId ?: return

        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isSaving = true,
                message = null
            )

            try {
                val updates = _uiState.value.items.mapNotNull { item ->
                    val qty = item.quantityInput.toDoubleOrNull() ?: return@mapNotNull null

                    BulkUpdateItem(
                        id = item.id,
                        name = item.name,
                        baseUnit = item.baseUnit,
                        safetyStock = item.safetyStock,
                        currentStock = qty,
                        isActive = item.isActive
                    )
                }

                val request = BulkSaveRequest(
                    storeId = storeId,
                    note = note,
                    updates = updates
                )

                val response = repository.bulkSaveInventory(request).getOrThrow()

                if (!response.ok) {
                    throw IllegalStateException(response.message ?: "재고 저장 실패")
                }

                _uiState.value = _uiState.value.copy(
                    isSaving = false,
                    message = response.message ?: "재고가 저장되었습니다."
                )

                load(storeId)
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isSaving = false,
                    message = e.message ?: "재고 저장 실패"
                )
            }
        }
    }

    fun clearMessage() {
        _uiState.value = _uiState.value.copy(message = null)
    }

    private fun formatQty(value: Double): String {
        return if (value % 1.0 == 0.0) {
            value.toInt().toString()
        } else {
            value.toString()
        }
    }
}