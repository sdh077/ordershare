package com.sdh.ordershare.data.remote

import com.sdh.ordershare.data.model.BulkSaveRequest
import com.sdh.ordershare.data.model.CommonApiResponse
import com.sdh.ordershare.data.model.InventoryListResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface InventoryApi {
    @GET("api/inventory/list")
    suspend fun getInventoryList(
        @Query("storeId") storeId: String
    ): InventoryListResponse

    @POST("api/inventory/bulk-save")
    suspend fun bulkSaveInventory(
        @Body body: BulkSaveRequest
    ): CommonApiResponse
}