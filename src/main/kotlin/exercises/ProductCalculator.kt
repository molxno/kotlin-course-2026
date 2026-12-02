package org.example.exercises

import java.math.BigDecimal
import java.math.RoundingMode
import java.text.DecimalFormat

/**
 * Ejercicio: organiza una calculadora de productos usando funciones
 *
 * Crea un programa que calcule el precio final de un producto.
 *
 * Datos del producto:
 * - Nombre del producto: "Curso de Kotlin"
 * - Precio por unidad: 99.0
 * - Cantidad: 2
 * - Porcentaje de descuento: 10.0
 * - Porcentaje de impuestos: 7.0
 *
 * El programa debe calcular:
 * - Subtotal
 * - Cantidad descontada
 * - Precio después del descuento
 * - Cantidad de impuestos
 * - Precio final
 *
 * Requisitos:
 * - Crea funciones sin parámetros para mostrar los mensajes de bienvenida y despedida.
 * - Crea funciones con parámetros de entrada para mostrar la información del producto y el resumen final.
 * - Crea funciones con valor de retorno para calcular las diferentes cantidades.
 * - Llama a todo desde main.
 */

fun main() {
    val name = "Curso de Kotlin"
    val price = BigDecimal.valueOf(99.0)
    val quantity = 2
    val discount = BigDecimal.valueOf(10.00)
    val tax = BigDecimal.valueOf(7.00)

    welcome()
    showProductInfo(name, price, quantity, discount, tax)
    val subtotal = calculateSubtotal(price, quantity)
    val discountedAmount = calculatePercentageAmount(subtotal, discount)
    val priceAfterDiscount = subtotal.subtract(discountedAmount)
    val taxAmount = calculatePercentageAmount(priceAfterDiscount, tax)
    val finalPrice = priceAfterDiscount.add(taxAmount)

    showSummary(subtotal, discountedAmount, priceAfterDiscount, taxAmount, finalPrice)
    farewell()
}

fun welcome() {
    println("Welcome!")
}

fun farewell() {
    println("Bye! See you later")
}

fun showProductInfo(name: String, price: BigDecimal, quantity: Int, discount: BigDecimal, tax: BigDecimal) {
    val money = DecimalFormat("#,##0.00")
    val percentage = DecimalFormat("##.#")
    println("Product: $name")
    println("Price: ${money.format(price)}")
    println("Quantity: $quantity")
    println("Discount: ${percentage.format(discount)}%")
    println("Taxes: ${percentage.format(tax)}%")
}

fun showSummary(
    subtotal: BigDecimal,
    discountedAmount: BigDecimal,
    priceAfterDiscount: BigDecimal,
    taxAmount: BigDecimal,
    finalPrice: BigDecimal
) {
    val money = DecimalFormat("#,##0.00")
    println("---------------------------")
    println("Subtotal: $${money.format(subtotal)}")
    println("Discounted amount: -$${money.format(discountedAmount)}")
    println("Price after discount: $${money.format(priceAfterDiscount)}")
    println("Tax amount: +$${money.format(taxAmount)}")
    println("Final price: $${money.format(finalPrice)}")
}

fun calculateSubtotal(price: BigDecimal, quantity: Int): BigDecimal =
    price.multiply(BigDecimal.valueOf(quantity.toLong()))

fun calculatePercentageAmount(amount: BigDecimal, percentage: BigDecimal): BigDecimal {
    val base = BigDecimal("100")
    val rate = percentage.divide(base, 4, RoundingMode.HALF_UP)
    return amount.multiply(rate).setScale(2, RoundingMode.HALF_UP)
}
