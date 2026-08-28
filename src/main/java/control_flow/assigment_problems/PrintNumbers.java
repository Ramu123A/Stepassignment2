package control_flow.assigment_problems;

/**
 * P3. Print Numbers 1 to N
 * Scenario: Warm-up drill to print countup using a for loop from 1 to N.
 */
public class PrintNumbers {
    public static void printNumbersUpToN(int n) {
        for (int i = 1; i <= n; i++) {
            System.out.print(i + (i == n ? "" : " "));
        }
        System.out.println();
    }
}
