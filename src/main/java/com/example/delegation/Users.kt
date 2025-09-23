package com.example.delegation
import kotlin.properties.Delegates
class Users {
    var userName: String by NonEmptyStringDelegate("abc")

    val email: String by lazy {
        println("Email is initialized")
        "sumit@gmail.com"
    }

    var name: String by Delegates.observable("sumit") { prop, old, new ->
        println("$old -> $new")
    }

}