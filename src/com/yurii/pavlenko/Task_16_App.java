package com.yurii.pavlenko;

/**
 * Task 16: Converting access code for secure sharing.
 * Demonstrates explicit type conversion from int to String.
 */
public class Task_16_App {
    public static void main(String[] args) {
        // 1. Create a secret access code as an integer
        int accessCode = 774109;

        // 2. Convert the integer to a String explicitly (Clean Code approach)
        String sharedCode = String.valueOf(accessCode);

        // 3. Output the result to the screen
        System.out.println("Secure access code for message: " + sharedCode);

        // Let's verify it's a String by checking length (int doesn't have .length())
        System.out.println("Length of the shared code: " + sharedCode.length());
    }
}