package com.example.hw2_m5.domain.model

enum class TypeOfOperation(
    val value: String
) {
    INCREMENT("increment"),
    DECREMENT("decrement"),
    RESET("reset"),
    EMPTY("");

    companion object {
        fun valueOf(operation: String?) = operation?.let {
            TypeOfOperation.entries.first { operation == it.value  }
        }?: EMPTY
    }
}

