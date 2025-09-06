package com.tdn.onlineordermanager.data.model

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.tdn.onlineordermanager.R
import kotlinx.serialization.Serializable

@Serializable
enum class ServiceType {
    DINE_IN,
    TAKEAWAY,
    DELIVERY
}

@Composable
fun GetServiceTypeDesc(serviceType: ServiceType): String {
    return when (serviceType) {
        ServiceType.DINE_IN -> stringResource(R.string.dineIn)
        ServiceType.TAKEAWAY -> stringResource(R.string.pickUp)
        ServiceType.DELIVERY -> stringResource(R.string.delivery)
    }
}
