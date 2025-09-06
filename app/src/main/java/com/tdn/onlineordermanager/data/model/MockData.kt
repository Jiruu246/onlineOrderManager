package com.tdn.onlineordermanager.data.model

object MockData {
    val sampleOrders = listOf(
        Order(
            id = "12093",
            tableNumber = "5",
            serviceType = ServiceType.DINE_IN,
            items = listOf(
                OrderItem("Margherita Pizza", 2),
                OrderItem("Caesar Salad", 1),
                OrderItem("Coca Cola", 2, "Extra ice")
            )
        ),
        Order(
            id = "05896",
            tableNumber = "12",
            serviceType = ServiceType.DINE_IN,
            items = listOf(
                OrderItem("Grilled Chicken", 1),
                OrderItem("Mashed Potatoes", 1),
                OrderItem("Green Beans", 1)
            )
        ),
        Order(
            id = "90678",
            tableNumber = "Takeaway",
            serviceType = ServiceType.TAKEAWAY,
            items = listOf(
                OrderItem("Fish & Chips", 2),
                OrderItem("Onion Rings", 1),
                OrderItem("Lemonade", 2)
            )
        ),
        Order(
            id = "67908",
            tableNumber = "Delivery",
            serviceType = ServiceType.DELIVERY,
            items = listOf(
                OrderItem("Beef Burger", 1, "No pickles"),
                OrderItem("Sweet Potato Fries", 1),
                OrderItem("Milkshake Vanilla", 1)
            )
        )
    )
}