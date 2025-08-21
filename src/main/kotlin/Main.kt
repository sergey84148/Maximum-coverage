package ru.netology

fun main(amount: Double, cardType: String): Double {
    return when (cardType) {
        "Mastercard", "Maestro" -> {
            if (amount in 30000.0..75000.0) 0.0
            else amount * 0.006 + 20.0
        }
        "Visa", "Мир" -> amount * 0.0075 + 35.0
        "VK Pay" -> 0.0
        else -> throw IllegalArgumentException("Unsupported card type")
    }
}