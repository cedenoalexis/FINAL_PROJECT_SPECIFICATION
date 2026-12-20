/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package newtonpolynomial;

/**
 *
 * @author Asus
 */
public class NewtonPolynomial {

    /**
     * @param args the command line arguments
     */
    
/**
 * CEDENO - Newton's Method Root Finder
 * Model Class
 */
    private double[] coefficients;
    private double tolerance;
    private int maxIterations;

    // Default constructor
    public NewtonPolynomial() {
        this(new double[]{1.0, 0.0, -2.0},
                1e-7, 50);
    }

    // Parameterized constructor
    public NewtonPolynomial(
            double[] coefficients,
            double tolerance,
            int maxIterations) {

        setCoefficients(coefficients);
        setTolerance(tolerance);
        setMaxIterations(maxIterations);
    }

    // Getters
    public double[] getCoefficients() {
        return coefficients.clone();
    }

    public double getTolerance() {
        return tolerance;
    }

    public int getMaxIterations() {
        return maxIterations;
    }

    // Validate polynomial coefficients
    public void setCoefficients(double[] coefficients) {

        if (coefficients == null
                || coefficients.length < 2
                || coefficients.length > 11) {

            System.out.println(
                    "Error: Use 2 to 11 coefficients.");

            this.coefficients =
                    new double[]{1.0, 0.0, -2.0};

            return;
        }

        boolean valid = true;

        for (double c : coefficients) {
            if (!Double.isFinite(c)) {
                valid = false;
            }
        }

        if (!valid || Math.abs(coefficients[0]) < 1e-12) {

            System.out.println(
                    "Invalid coefficients. Using x^2 - 2.");

            this.coefficients =
                    new double[]{1.0, 0.0, -2.0};

        } else {

            this.coefficients = coefficients.clone();
        }
    }

    // Validate tolerance
    public void setTolerance(double tolerance) {

        if (!Double.isFinite(tolerance)
                || tolerance <= 0
                || tolerance >= 1) {

            System.out.println(
                    "Invalid tolerance. Using 1e-7.");

            this.tolerance = 1e-7;

        } else {

            this.tolerance = tolerance;
        }
    }

    // Validate maximum iterations
    public void setMaxIterations(int maxIterations) {

        if (maxIterations < 1 || maxIterations > 500) {

            System.out.println(
                    "Invalid iterations. Using 50.");

            this.maxIterations = 50;

        } else {

            this.maxIterations = maxIterations;
        }
    }

    // Evaluate polynomial using Horner's method
    public double evaluate(double x) {

        double result = 0.0;

        for (double coefficient : coefficients) {
            result = result * x + coefficient;
        }

        return result;
    }

    // Calculate polynomial derivative
    public double derivative(double x) {

        double result = 0.0;

        int degree = coefficients.length - 1;

        for (int i = 0; i < degree; i++) {

            result = result * x
                    + coefficients[i] * (degree - i);
        }

        return result;
    }

    // Check if derivative is valid
    public boolean hasValidDerivative(double x) {

        return Double.isFinite(derivative(x))
                && Math.abs(derivative(x)) >= 1e-12;
    }

    // Calculate next Newton estimate
    public double nextEstimate(double x) {

        double slope = derivative(x);

        if (!Double.isFinite(slope)
                || Math.abs(slope) < 1e-12) {

            return Double.NaN;
        }

        return x - evaluate(x) / slope;
    }

    // Find approximate root
    public double findRoot(double initialGuess) {

        if (!Double.isFinite(initialGuess)) {
            return Double.NaN;
        }

        double x = initialGuess;

        for (int i = 0; i < maxIterations; i++) {

            double next = nextEstimate(x);

            if (!Double.isFinite(next)) {
                return Double.NaN;
            }

            if (Math.abs(next - x) < tolerance
                    || Math.abs(evaluate(next)) < tolerance) {

                return next;
            }

            x = next;
        }

        return x;
    }

    // Display convergence table
    public void printConvergenceTable(
            double initialGuess) {

        if (!Double.isFinite(initialGuess)) {

            System.out.println(
                    "Initial guess must be finite.");

            return;
        }

        double x = initialGuess;

        System.out.println(
                "\nNEWTON'S METHOD CONVERGENCE TABLE");

        System.out.printf(
            "%-8s %-18s %-18s %-18s %-18s%n",
            "Iter.", "x_n", "f(x_n)",
            "f'(x_n)", "x_(n+1)"
        );

        for (int i = 0; i < maxIterations; i++) {

            double fx = evaluate(x);
            double slope = derivative(x);
            double next = nextEstimate(x);

            System.out.printf(
                "%-8d %-18.9f %-18.9f %-18.9f %-18.9f%n",
                i, x, fx, slope, next
            );

            if (!Double.isFinite(next)) {

                System.out.println(
                    "Stopped: derivative is zero or result is invalid.");

                return;
            }

            if (Math.abs(next - x) < tolerance
                    || Math.abs(evaluate(next)) < tolerance) {

                System.out.println("Converged.");

                System.out.printf(
                    "Approximate root = %.10f%n", next);

                System.out.printf(
                    "Residual = %.10e%n",
                    Math.abs(evaluate(next)));

                return;
            }

            x = next;
        }

        System.out.println(
            "Stopped: maximum iterations reached.");

        System.out.printf(
            "Last estimate = %.10f%n", x);
    }
}