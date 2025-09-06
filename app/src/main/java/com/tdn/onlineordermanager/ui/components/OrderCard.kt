package com.tdn.onlineordermanager.ui.components

import android.widget.Space
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tdn.onlineordermanager.R
import com.tdn.onlineordermanager.data.model.GetServiceTypeDesc
import com.tdn.onlineordermanager.data.model.Order
import com.tdn.onlineordermanager.data.model.ServiceType
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun OrderCard(
    order: Order,
    showActionButtons: Boolean,
    onConfirmOrder: ((String) -> Unit)? = null,
    onCancelOrder: ((String) -> Unit)? = null
){
    Card (
        modifier = Modifier
            .fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(8.dp)
    ) {
        Column (
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ){
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ){
                Text(
                    text = if (order.serviceType == ServiceType.DINE_IN) {
                        "${stringResource(R.string.table)}: ${order.tableNumber}"
                    } else {
                        GetServiceTypeDesc(order.serviceType)
                    },
                    style = MaterialTheme.typography.titleMedium
                )
                ServiceTypeChip(serviceType = order.serviceType)
            }

            Text(
                text = SimpleDateFormat("hh:mm:ss a", Locale.getDefault())
                    .format(Date(order.timestamp)),
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(top = 4.dp)
            )

            Spacer(modifier = Modifier.height(12.dp))

            OrderItemsGrid(items = order.items)

            if(showActionButtons) {
                Spacer(modifier = Modifier.height(16.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Button(
                        onClick = {onConfirmOrder?.invoke(order.id)},
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(stringResource(R.string.confirm))
                    }

                    OutlinedButton(
                        onClick = { onCancelOrder?.invoke(order.id) },
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.error
                        )
                    ) {
                        Text(stringResource(R.string.cancelOrder))
                    }
                }
            }
        }
    }
}