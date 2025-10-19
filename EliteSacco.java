/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qn2.question_two_elitesacco;

/**
 *
 * @author Yoga
 */

import java.util.Scanner;

public class EliteSacco {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the principal amount: ");
        double principal = scanner.nextDouble();

        System.out.print("Enter the time period in years: ");
        int years = scanner.nextInt();

        double futureValueForLoop = calculateFutureValueWithForLoop(principal, years);
        double futureValueWhileLoop = calculateFutureValueWithWhileLoop(principal, years);

        System.out.println("\n--- Using for loop ---");
        System.out.printf("The value of the investment after %d years is: %.2f\n", years, futureValueForLoop);

        System.out.println("\n--- Using while loop ---");
        System.out.printf("The value of the investment after %d years is: %.2f\n", years, futureValueWhileLoop);

        scanner.close();
    }

    public static double calculateFutureValueWithForLoop(double principal, int years) {
        double futureValue = principal;
        for (int i = 0; i < years; i++) {
            futureValue *= 1.05; // 5% interest rate
        }
        return futureValue;
    }

    public static double calculateFutureValueWithWhileLoop(double principal, int years) {
        double futureValue = principal;
        int i = 0;
        while (i < years) {
            futureValue *= 1.05; // 5% interest rate
            i++;
        }
        return futureValue;
    }
}

