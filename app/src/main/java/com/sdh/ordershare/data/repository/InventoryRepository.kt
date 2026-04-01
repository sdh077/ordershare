package com.sdh.ordershare.data.repository

import com.sdh.ordershare.data.model.BulkSaveRequest
import com.sdh.ordershare.data.model.CommonApiResponse
import com.sdh.ordershare.data.model.InventoryListResponse
import com.sdh.ordershare.data.remote.ApiProvider

class InventoryRepository {

    private val api = ApiProvider.inventoryApi

    suspend fun getInventoryList(storeId: String): Result<InventoryListResponse> {
        return runCatching {
            api.getInventoryList(storeId)
        }
    }

    suspend fun bulkSaveInventory(body: BulkSaveRequest): Result<CommonApiResponse> {
        return runCatching {
            api.bulkSaveInventory(body)
        }
    }
}