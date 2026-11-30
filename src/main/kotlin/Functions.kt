package org.example

fun main() {
    showProduct("Cafe")
    val breakfast = "bread"
    showProduct(breakfast)
    showProduct()
    println("Subtotal: ${calculateProductTotal(3000.00, 2)}")
}

 // Function with input parameters
fun showProduct(productName: String = "No name") {
    println("Product name: $productName")
}

 // Function with output parameters
 fun calculateProductTotal(price: Double, quantity: Int): Double {
     return price * quantity
 }