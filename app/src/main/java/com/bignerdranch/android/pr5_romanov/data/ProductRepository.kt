package com.bignerdranch.android.pr5_romanov.data

import java.util.Locale

object ProductRepository {
    private val categories: List<String> = listOf(
        "Молочные продукты и яйца",
        "Сладости",
        "Напитки"
    )

    val products: List<Product> = listOf(
        Product(
            id = 1,
            name = "Молоко",
            amount = 15,
            price = 80.9,
            category = categories[0]
        ),
        Product(
            id = 2,
            name = "Яйцо",
            amount = 30,
            price = 20.5,
            category = categories[0]
        ),
        Product(
            id = 3,
            name = "Печенье",
            amount = 50,
            price = 15.99,
            category = categories[1]
        ),
        Product(
            id = 4,
            name = "Коробка чая",
            amount = 50,
            price = 15.99,
            category = categories[2]
        ),
    )



    fun getById(id: Int): Product? = products.firstOrNull { it.id == id }

    fun formatPrice(price: Double): String {
        return String.format(Locale.getDefault(), "%.2f руб.", price)
    }

    fun formatAmount(amount: Int): String {
        return String.format("%d шт.", amount)
    }

    fun formatAmountTea(amount: Int): String {
        return String.format("%d пачек", amount)
    }
}