package com.tdn.onlineordermanager.repository

import com.tdn.onlineordermanager.data.model.MockData
import com.tdn.onlineordermanager.data.model.Order
import com.tdn.onlineordermanager.data.model.OrderStatus
import com.tdn.onlineordermanager.data.model.ServiceType
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class OrderRepository {
    private val _orders = MutableStateFlow<List<Order>>(emptyList())
    val orders: Flow<List<Order>> = _orders.asStateFlow()

    private val repositoryScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    //TODO: replace with actual websocket implementation
//    private val webSocketService = WebSocketService()

    init {
        startListeningForOrders()
    }

    private fun startListeningForOrders() {
        _orders.value = MockData.sampleOrders

//        repositoryScope.launch {
//            webSocketService.connect("ws://your-websocket-url")
//            webSocketService.orderUpdates.collect { newOrder ->
//                addNewOrder(newOrder)
//            }
//        }

        repositoryScope.launch {
            simulateOrderUpdates(0)
        }
    }

    private suspend fun simulateOrderUpdates(id: Int) {
        delay(30000)
        val newOrder = Order(
            id = "$id",
            tableNumber = "${(1..99).random()}",
            serviceType = ServiceType.entries.toTypedArray().random(),
            items = MockData.sampleOrders.random().items
        )
        addNewOrder(newOrder)

        simulateOrderUpdates(id + 1)
    }

    private fun addNewOrder(order: Order) {
        val currentOrders = _orders.value.toMutableList()
        currentOrders.add(order)
        _orders.value = currentOrders
    }

    //TODO: This loop through the existing order list to find the order with the given ID and update its status to CONFIRMED
    // and it seems pretty slow if we have a lot of orders. The same applied with all the below functions
    fun confirmOrder(orderId: String) {
        updateOrderStatus(orderId, OrderStatus.CONFIRMED)
    }

    fun cancelOrder(orderId: String) {
        updateOrderStatus(orderId, OrderStatus.CANCELLED)
    }

    private fun updateOrderStatus(orderId: String, newStatus: OrderStatus) {
        val currentOrders = _orders.value.toMutableList()
        val orderIndex = currentOrders.indexOfFirst { it.id == orderId }
        if (orderIndex != -1) {
            currentOrders[orderIndex] = currentOrders[orderIndex].copy(status = newStatus)
            _orders.value = currentOrders
        }
    }

    fun disconnect() {
        //TODO: implement
//        webSocketService.disconnect()
        println("Disconnected");
    }
}