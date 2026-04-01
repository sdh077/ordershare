package com.sdh.ordershare.ui.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(
    onGoInventory: () -> Unit,
    onGoSnapshot: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "ordershare 홈",
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "테스트 store 기준으로 재고 기능을 확인합니다.",
            style = MaterialTheme.typography.bodyMedium
        )

        Button(
            onClick = onGoInventory,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("재고 수정")
        }

        Button(
            onClick = onGoSnapshot,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("재고 스냅샷")
        }

        OutlinedButton(
            onClick = onLogout,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("로그아웃")
        }
    }
}