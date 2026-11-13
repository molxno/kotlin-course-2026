package org.example

fun main() {
    showProduct("Cafe")
    val breakfast = "bread"
    showProduct(breakfast)
    showProduct()
}

fun showProduct(productName: String = "No name") {
    println("Product name: $productName")
}