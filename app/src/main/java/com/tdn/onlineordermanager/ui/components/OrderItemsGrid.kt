package com.tdn.onlineordermanager.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.dp
import com.tdn.onlineordermanager.data.model.OrderItem

@Composable
fun OrderItemsGrid(items: List<OrderItem>) {
    val configuration = LocalConfiguration.current
    val screenWith = configuration.screenWidthDp.dp

    val minItemWidth = 200.dp
    val columnNumber = (screenWith / minItemWidth).toInt()

    Column {
        Spacer(modifier = Modifier.height(8.dp))

        //Items arranged in columns
        items.chunked(columnNumber).forEach { row ->
            Row (
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                row.forEach { item ->
                    Box(modifier = Modifier.weight(1f)) {
                        OrderItemGridElement(item = item)
                    }
                }

                repeat(columnNumber - row.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }

}