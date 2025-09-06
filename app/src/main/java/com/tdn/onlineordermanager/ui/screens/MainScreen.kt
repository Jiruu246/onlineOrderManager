package com.tdn.onlineordermanager.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.tdn.onlineordermanager.R
import com.tdn.onlineordermanager.ui.components.OrderList
import com.tdn.onlineordermanager.viewmodel.OrderViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen (
    orderViewModel: OrderViewModel,
    onNavigateToCancelled: () -> Unit
) {
    val uiState by orderViewModel.uiState.collectAsStateWithLifecycle()
    var selectedTabIndex by remember { mutableIntStateOf(0) }

    val tabs = listOf(
        stringResource(R.string.toBeConfirmed),
        stringResource(R.string.confirmed)
    )

    Scaffold (
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.orderConfirmation)) },
                actions = {
                    IconButton(onClick = onNavigateToCancelled) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = stringResource(R.string.cancelledOrders)
                        )
                    }
                }

            )
        }
    ) { paddingValues ->
        Column (modifier = Modifier
            .fillMaxSize()
            .padding(paddingValues)
        ) {
            TabRow(selectedTabIndex = selectedTabIndex) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        text = { Text(title) },
                        selected = selectedTabIndex == index,
                        onClick = { selectedTabIndex = index }
                    )
                }
            }
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp)
            ) {
                when (selectedTabIndex) {
                    0 -> OrderList(
                        orders = uiState.pendingOrders,
                        showActionButtons = true,
                        onConfirmOrder = orderViewModel::confirmOrder,
                        onCancelOrder = orderViewModel::cancelOrder
                    )

                    1 -> OrderList(
                        orders = uiState.confirmedOrders,
                        showActionButtons = false
                    )
                }
            }
        }
    }
}