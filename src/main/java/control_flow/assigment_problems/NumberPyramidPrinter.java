package control_flow.assigment_problems;

/**
 * P1. Number Pyramid Pattern Printer
 * Scenario: Nested loops to print numeric pyramid, one row taller than the last.
 */
public class NumberPyramidPrinter {
    public static void printNumberPyramid(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + (j == i ? "" : " "));
            }
            System.out.println();
        }
    }
}
