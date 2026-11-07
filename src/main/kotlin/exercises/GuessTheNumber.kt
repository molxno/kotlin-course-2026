package org.example.exercises

/**
Juego de adivinar un número:
Crea un programa en el que el usuario tenga que adivinar un número secreto.

Reglas del juego:
- El número secreto será fijo.
- El usuario debe introducir números entre 1 y 10.
- El usuario tendrá un máximo de 3 intentos.
- Si el usuario introduce un número fuera del rango, debe mostrarse un mensaje de error.
- Un número fuera del rango no debe consumir un intento.
- Si el usuario acierta, debe mostrarse un mensaje de victoria y terminar el juego.
- Si el usuario falla, el programa debe indicar si el número secreto es mayor o menor.
- Si el usuario agota todos los intentos, debe mostrarse un mensaje de derrota.

Ejemplo:
- Número secreto: 7
- Intentos máximos: 3
- Rango válido: 1..10

El programa debe calcular:
- Cuántos intentos ha utilizado el usuario.
- Cuántos intentos le quedan.
- Si ha ganado o ha perdido.

Conceptos que debes utilizar:
- val
- var
- readln()
- toInt()
- if
- else if
- else
- rangos con in o !in
- while
- break
- continue
 */

const val secretNumber: Int = 7

fun main() {
    val maxAttempts: Int = 3
    var attempts: Int = 0

    while (attempts < maxAttempts) {
        print("Type a number: ")
        val number = readln().toInt()

        if (number !in 1..10) {
            println("Invalid number")
            continue
        }

        attempts += 1

        if (number == secretNumber) {
            println("You won!")
            break
        } else if (attempts  <= 2) {
            if (number > secretNumber) {
                println("The secret number it´s a smaller number")
            } else {
                println("The secret number it´s a larger number")
            }
            println("$attempts attempts used")
            println("You have ${maxAttempts - attempts} attempts left")
            println("Try again...")
        } else {
            println("You lost")
        }
    }
}