package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

    }

    public static boolean isPositive(int number) {
        return number > 0;
    }

    public static int multiply(int number1, int number2) {
        return number1 * number2;
    }

    public static String getFirstLetter(String text) {
        if (text == null || text.isEmpty()) {
            return null;
        }

        return text.substring(0, 1);
    }

    public static int divide(int number1, int number2) {
        if (number2 == 0) {
            throw new IllegalArgumentException("Cannot divide by zero. Hello from GitHub actions!");
        }

        return number1 / number2;
    }

    public static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }

        for (int divisor = 2; divisor < number; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }

        return true;
    }
}
