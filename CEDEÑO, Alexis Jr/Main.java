/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Asus
 */

import java.util.Scanner;
import newtonpolynomial.NewtonPolynomial;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println(" CEDENO: NEWTON'S METHOD ROOT FINDER");
        System.out.println(" FOR POLYNOMIALS");
        System.out.println("==========================================");

        System.out.println(
                "Enter coefficients from highest power to constant.");

        int count = readInt(input,
                "Number of coefficients (2-11): ");

        if (count < 2 || count > 11) {

            System.out.println(
                    "Invalid count. Using x^2 - 2.");

            count = 3;
        }

        double[] coefficients = new double[count];

        for (int i = 0; i < count; i++) {

            coefficients[i] = readDouble(input,
                    "Coefficient " + (i + 1) + ": ");
        }

        double tolerance = readDouble(input,
                "Tolerance (0 < value < 1): ");

        int maxIterations = readInt(input,
                "Maximum iterations (1-500): ");

        NewtonPolynomial model =
                new NewtonPolynomial(
                        coefficients,
                        tolerance,
                        maxIterations);

        int choice;

        do {

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Evaluate polynomial");
            System.out.println("2. Evaluate derivative");
            System.out.println("3. Run Newton's method");
            System.out.println("0. Exit");

            choice = readInt(input, "Choose: ");

            switch (choice) {

                case 1:

                    double x1 = readDouble(input,
                            "Enter x: ");

                    System.out.printf(
                            "f(%.6f) = %.10f%n",
                            x1, model.evaluate(x1));

                    break;

                case 2:

                    double x2 = readDouble(input,
                            "Enter x: ");

                    System.out.printf(
                            "f'(%.6f) = %.10f%n",
                            x2, model.derivative(x2));

                    break;

                case 3:

                    double guess = readDouble(input,
                            "Enter initial guess x0: ");

                    model.printConvergenceTable(guess);

                    break;

                case 0:

                    System.out.println("Program ended.");
                    break;

                default:

                    System.out.println(
                            "Invalid menu choice.");
            }

        } while (choice != 0);

        input.close();
    }

    private static int readInt(
            Scanner input, String prompt) {

        while (true) {

            System.out.print(prompt);

            if (input.hasNextInt()) {
                return input.nextInt();
            }

            System.out.println(
                    "Please enter a whole number.");

            input.next();
        }
    }

    private static double readDouble(
            Scanner input, String prompt) {

        while (true) {

            System.out.print(prompt);

            if (input.hasNextDouble()) {
                return input.nextDouble();
            }

            System.out.println(
                    "Please enter a valid number.");

            input.next();
        }
    }
}