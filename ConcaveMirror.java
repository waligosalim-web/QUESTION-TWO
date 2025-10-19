/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package qn2.question_two_concavemirror;

/**
 *
 * @author Yoga
 */
import java.util.Scanner;

public class ConcaveMirror {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the object distance u (in cm): ");
        double u = scanner.nextDouble();

        System.out.print("Enter the image distance v (in cm): ");
        double v = scanner.nextDouble();

        Mirror mirror = new Mirror(u, v);

        double focalLength = mirror.calculateFocalLength();

        System.out.println("\n--- Mirror Details ---");
        System.out.printf("Object Distance (u): %.2f cm\n", mirror.getObjectDistance());
        System.out.printf("Image Distance (v): %.2f cm\n", mirror.getImageDistance());
        System.out.printf("Focal Length (f): %.2f cm\n", focalLength);

        if (mirror.isAcceptable()) {
            System.out.println("The mirror is acceptable.");
        } else {
            System.out.println("The mirror is not acceptable.");
        }

        scanner.close();
    }
}