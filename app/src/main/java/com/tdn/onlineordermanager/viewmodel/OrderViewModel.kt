package com.tdn.onlineordermanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tdn.onlineordermanager.data.model.Order
import com.tdn.onlineordermanager.data.model.OrderStatus
import com.tdn.onlineordermanager.repository.OrderRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class OrderViewModel : ViewModel() {
    private val repository = OrderRepository()

    private val _uiState = MutableStateFlow(OrderUiState())
    val uiState: StateFlow<OrderUiState> = _uiState.asStateFlow()

    init {
        observeOrders()
    }

    private fun observeOrders() {
        viewModelScope.launch {
            repository.orders.collect { orders ->
                _uiState.value = _uiState.value.copy(
                    pendingOrders = orders.filter { it.status == OrderStatus.PENDING },
                    confirmedOrders = orders.filter { it.status == OrderStatus.CONFIRMED },
                    cancelledOrders = orders.filter { it.status == OrderStatus.CANCELLED }
                )
            }
        }
    }

    fun confirmOrder(orderId: String) {
        viewModelScope.launch {
            repository.confirmOrder(orderId)
        }
    }

    fun cancelOrder(orderId: String) {
        viewModelScope.launch {
            repository.cancelOrder(orderId)
        }
    }

    override fun onCleared() {
        super.onCleared()
        repository.disconnect()
    }
}

data class OrderUiState(
    val pendingOrders: List<Order> = emptyList(),
    val confirmedOrders: List<Order> = emptyList(),
    val cancelledOrders: List<Order> = emptyList(),
    val isLoading: Boolean = false
)