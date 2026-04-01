package com.sdh.ordershare.data.repository

import com.sdh.ordershare.data.model.InventoryItemSimple
import com.sdh.ordershare.data.model.InventorySnapshot
import com.sdh.ordershare.data.remote.SupabaseProvider
import io.github.jan.supabase.annotations.SupabaseExperimental
import io.github.jan.supabase.postgrest.from

class InventorySnapshotRepository {

    private val client = SupabaseProvider.client

    @OptIn(SupabaseExperimental::class)
    suspend fun getInventoryItems(storeId: String): Result<List<InventoryItemSimple>> {
        return runCatching {
            client
                .from("inventory_items")
                .select {
                    filter {
                        eq("store_id", storeId)
                        eq("is_active", true)
                    }
                }
                .decodeList<InventoryItemSimple>()
                .sortedBy { it.name }
        }
    }

    @OptIn(SupabaseExperimental::class)
    suspend fun getSnapshots(storeId: String): Result<List<InventorySnapshot>> {
        return runCatching {
            client
                .from("inventory_snapshots")
                .select {
                    filter {
                        eq("store_id", storeId)
                    }
                }
                .decodeList<InventorySnapshot>()
                .sortedByDescending { it.snapshotAt }
        }
    }
}