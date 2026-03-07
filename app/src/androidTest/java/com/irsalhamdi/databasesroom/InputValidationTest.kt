package com.irsalhamdi.databasesroom

import org.junit.Test
import org.junit.Assert.assertTrue
import org.junit.Assert.assertFalse
import com.irsalhamdi.databasesroom.util.InputValidator

class InputValidationTest {
    @Test
    fun inputValidator_returnsFalse_whenValidInput() {
        val result = InputValidator.isValidInput("")

        assertFalse(result)
    }

    @Test
    fun inputValidator_returnsFalse_whenNullInput() {
        val result = InputValidator.isValidInput(null)

        assertFalse(result)
    }

    @Test
    fun inputValidator_returnsFalse_whenOnlySpacesInput() {
        val result = InputValidator.isValidInput("   ")

        assertFalse(result)
    }

    @Test
    fun inputValidator_returnsTrue_whenValidInput() {
        val result = InputValidator.isValidInput("test")

        assertTrue(result)
    }
}