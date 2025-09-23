package com.example.delegation

import kotlin.properties.ReadOnlyProperty
import kotlin.reflect.KProperty

class NonEmptyStringDelegate(private val value:  String="") : ReadOnlyProperty<Any?, String> {
    operator fun setValue(thisRef: Any?, property: KProperty<*>,newValue: String): String {
        if(newValue.isEmpty()) {
            throw IllegalArgumentException("Value cannot be empty")
        }
        return newValue
    }

    override operator fun getValue(thisRef: Any?, property: KProperty<*>): String {
        return value
    }
}