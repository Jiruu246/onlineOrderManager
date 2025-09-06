package com.tdn.onlineordermanager.data.model

import kotlinx.serialization.Serializable

@Serializable
data class OrderItem(
    val name: String,
    val quantity: Int,
    val specialInstructions: String? = null
)
