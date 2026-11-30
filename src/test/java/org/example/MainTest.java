package org.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class MainTest {
    // Easy 1
    @Test
    void isPositive_shouldReturnTrue_whenNumberBiggerThan0() {
        //Given
        int number = 2;
        boolean expected = true;

        //When
        boolean actual = Main.isPositive(number);

        //Then
        assertEquals(expected, actual);
    }

    @Test
    void isPositive_shouldReturnFalse_whenNumberSmallerOrEqualTo0() {
        //Given
        int number = -4;
        boolean expected = false;

        //When
        boolean actual = Main.isPositive(number);

        //Then
        assertEquals(expected, actual);
    }

    //Easy 2
    @Test
    void multiply_shouldReturn6() {
        //Given
        int number1 = 2;
        int number2 = 3;
        int expected = 6;

        //When
        int actual = Main.multiply(number1, number2);

        //Then
        assertEquals(expected, actual);
    }

    @Test
    void multiply_shouldReturn50() {
        //Given
        int number1 = 5;
        int number2 = 10;
        int expected = 50;

        //When
        int actual = Main.multiply(number1, number2);

        //Then
        assertEquals(expected, actual);
    }

    //Medium 1
    @Test
    void getFirstLetter_shouldReturnNull_whenNullText() {
        // Given
        String text = null;

        // When
        String actual = Main.getFirstLetter(text);

        // Then
        assertNull(actual);
    }

    @Test
    void getFirstLetter_shouldReturnNull_whenEmptyText() {
        // Given
        String text = "";

        // When
        String actual = Main.getFirstLetter(text);

        // Then
        assertNull(actual);
    }

    @Test
    void returnsFirstLetter_whenTextIsNotEmpty() {
        // Given
        String text = "Hallo";
        String expected = "H";

        // When
        String actual = Main.getFirstLetter(text);

        // Then
        assertNotNull(actual);
        assertEquals(expected, actual);
    }

    //Medium 2
    @Test
    void divide_throwsIllegalArgumentException_whenDivisorIsZero() {
        // Given
        int number1 = 10;
        int number2 = 0;

        // When / Then
        assertThrows(IllegalArgumentException.class,
                () -> Main.divide(number1, number2));
    }

    //Bonus 1
    @Test
    void twoIsPrime() {
        // Given
        int number = 2;

        // When
        boolean actual = Main.isPrime(number);

        // Then
        assertTrue(actual);
    }

    @Test
    void seventeenIsPrime() {
        // Given
        int number = 17;

        // When
        boolean actual = Main.isPrime(number);

        // Then
        assertTrue(actual);
    }

    @Test
    void oneIsNotPrime() {
        // Given
        int number = 1;

        // When
        boolean actual = Main.isPrime(number);

        // Then
        assertFalse(actual);
    }

    @Test
    void tenIsNotPrime() {
        // Given
        int number = 10;

        // When
        boolean actual = Main.isPrime(number);

        // Then
        assertFalse(actual);
    }

    @Test
    void twentyFiveIsNotPrime() {
        // Given
        int number = 25;

        // When
        boolean actual = Main.isPrime(number);

        // Then
        assertFalse(actual);
    }
}