package org.avent.adventofcode

import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.catchThrowable
import org.avent.adventofcode.day1.InvalidRotationException
import org.avent.adventofcode.day1.getSecretEntrancePassword
import org.junit.jupiter.api.Test
import java.io.BufferedReader
import java.io.StringReader

internal class SecretEntranceTest {

    @Test
    fun `should get password given rotation left by 1`() {
        // Given
        val instructionsText = "L1"
        val instructions = BufferedReader(StringReader(instructionsText))
        val expectedPassword = 0

        // When
        val password = getSecretEntrancePassword(instructions)

        // Then
        assertThat(password).isEqualTo(expectedPassword)
    }

    @Test
    fun `should get password given rotation right by 1`() {
        // Given
        val instructionsText = "R1"
        val instructions = BufferedReader(StringReader(instructionsText))
        val expectedPassword = 0

        // When
        val password = getSecretEntrancePassword(instructions)

        // Then
        assertThat(password).isEqualTo(expectedPassword)
    }

    @Test
    fun `should get password given rotation left to zero`() {
        // Given
        val instructionsText = "L50"
        val instructions = BufferedReader(StringReader(instructionsText))
        val expectedPassword = 1

        // When
        val password = getSecretEntrancePassword(instructions)

        // Then
        assertThat(password).isEqualTo(expectedPassword)
    }

    @Test
    fun `should get password given rotation right to zero`() {
        // Given
        val instructionsText = "R50"
        val instructions = BufferedReader(StringReader(instructionsText))
        val expectedPassword = 1

        // When
        val password = getSecretEntrancePassword(instructions)

        // Then
        assertThat(password).isEqualTo(expectedPassword)
    }

    @Test
    fun `should get password given multiple rotations`() {
        // Given
        val instructionsText = """
            L68
            L30
            R48
            L5
            R60
            L55
            L1
            L99
            R14
            L82
        """.trimIndent()
        val instructions = BufferedReader(StringReader(instructionsText))
        val expectedPassword = 3

        // When
        val password = getSecretEntrancePassword(instructions)

        // Then
        assertThat(password).isEqualTo(expectedPassword)
    }

    @Test
    fun `should fail to get password given invalid direction`() {
        // Given
        val instructionsText = """
            L68
            A30
            R48
        """.trimIndent()
        val instructions = BufferedReader(StringReader(instructionsText))

        // When
        val exception = catchThrowable { getSecretEntrancePassword(instructions) }

        // Then
        assertThat(exception).isInstanceOf(InvalidRotationException::class.java)
        assertThat(exception).hasMessageContaining("Invalid direction: A")
    }

    @Test
    fun `should fail to get password given invalid amount`() {
        // Given
        val instructionsText = """
            L68
            RR
        """.trimIndent()
        val instructions = BufferedReader(StringReader(instructionsText))

        // When
        val exception = catchThrowable { getSecretEntrancePassword(instructions) }

        // Then
        assertThat(exception).isInstanceOf(InvalidRotationException::class.java)
        assertThat(exception).hasMessageContaining("Invalid amount: R")
    }
}