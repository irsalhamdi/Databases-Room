package com.irsalhamdi.databasesroom.util

object InputValidator {
    fun isValidInput(input: String?): Boolean {
        return !input.isNullOrBlank() && input.trim().length > 3
    }
}