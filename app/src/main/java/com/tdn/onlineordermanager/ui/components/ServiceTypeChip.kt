package com.tdn.onlineordermanager.ui.components

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tdn.onlineordermanager.data.model.GetServiceTypeDesc
import com.tdn.onlineordermanager.data.model.ServiceType

@Composable
fun ServiceTypeChip(serviceType: ServiceType) {
    val color = when (serviceType) {
        ServiceType.DINE_IN -> MaterialTheme.colorScheme.primary
        ServiceType.TAKEAWAY -> MaterialTheme.colorScheme.secondary
        ServiceType.DELIVERY -> MaterialTheme.colorScheme.tertiary
    }

    Surface(
        color = color.copy(alpha = 0.1f),
        contentColor = color,
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.padding(4.dp)
    ){
        Text(
            text = GetServiceTypeDesc(serviceType),
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            fontSize = 12.sp,
        )
    }
}