package com.tdn.onlineordermanager.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.tdn.onlineordermanager.R
import com.tdn.onlineordermanager.data.model.Order

@Composable
fun OrderList (
    orders: List<Order>,
    showActionButtons: Boolean,
    onConfirmOrder: ((String) -> Unit)? = null,
    onCancelOrder: ((String) -> Unit)? = null,
) {
    if (orders.isEmpty()) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center

        ) {
            Text(
                text = stringResource(R.string.noOrderToDisplay),
                textAlign = TextAlign.Center
            )
        }
    } else {
        LazyColumn (
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(orders) { order ->
                OrderCard(
                    order = order,
                    showActionButtons = showActionButtons,
                    onConfirmOrder = onConfirmOrder,
                    onCancelOrder = onCancelOrder
                )
            }
        }
    }
}