package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TDDTest {

    //Aufgabe 1
    @Test
    void sum_shouldReturn5() {
        int expected = 5;
        int actual = TDD.sum(3, 2);
        assertEquals(expected, actual);
    }

    //Aufgabe 2
    @Test
    void isEven_shouldReturnTrue() {
        boolean expected = true;
        boolean actual = TDD.isEven(6);
        assertEquals(expected, actual);
    }

    //Aufgabe 3
    @Test
    void getFirstLetter_shouldReturnH() {
        String expected = "H";
        String actual = TDD.getFirstLetter("Hallo");
        assertEquals(expected, actual);
    }

    //Aufgabe 4
    @Test
    void reverseString_shouldReturnOllah() {
        String expected = "ollaH";
        String actual = TDD.reverseString("Hallo");
        assertEquals(expected, actual);
    }

    //Aufgabe 5
    @Test
    void isPalindrome_shouldReturnTrue() {
        boolean expected = true;
        boolean actual = TDD.isPalindrome("Otto");
        assertEquals(expected, actual);
    }

    //Aufgabe 6
    @Test
    void countVowels_shouldReturn2() {
        int expected = 2;
        int actual = TDD.countVowels("Java");
        assertEquals(expected, actual);
    }

    //Aufgabe 7
    @Test
    void factorial_shouldReturn120() {
        int expected = 120;
        int actual = TDD.factorial(5);
        assertEquals(expected, actual);
    }

    //Aufgabe 8
    @Test
    void fibonacci_shouldReturn8() {
        int expected = 8;
        int actual = TDD.fibonacci(6);
        assertEquals(expected, actual);
    }

    //Aufgabe 9
    @Test
    void mergesTwoArraysInOrder() {
        int[] a = {1, 2};
        int[] b = {3, 4};
        int[] expected = {1, 2, 3, 4};
        int[] actual = TDD.mergeArrays(a, b);
        assertArrayEquals(expected, actual);
    }
}