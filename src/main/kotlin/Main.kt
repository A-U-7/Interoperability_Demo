package com.kotlin_learning

import com.example.JavaGreat

fun main() {
    // interoperability between Kotlin and Java
    val javaCode = JavaGreat()
    val output = javaCode.sayHello()
    println(output)
}