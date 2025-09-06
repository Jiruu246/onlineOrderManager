package com.tdn.onlineordermanager.data.model

import kotlinx.serialization.Serializable

@Serializable
data class Order(
    val id: String,
    val tableNumber: String,
    val serviceType: ServiceType,
    val items: List<OrderItem>,
    val timestamp: Long = System.currentTimeMillis(),
    val status: OrderStatus = OrderStatus.PENDING
)