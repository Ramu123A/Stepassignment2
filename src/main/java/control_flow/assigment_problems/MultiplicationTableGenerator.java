package control_flow.assigment_problems;

/**
 * P4. Multiplication Table Generator With Input Validation
 * Scenario: Skip invalid candidate numbers (< 1) using continue; generate table for first valid candidate and break.
 */
public class MultiplicationTableGenerator {
    public static void generateFirstValidTable(int[] candidates) {
        for (int candidate : candidates) {
            if (candidate < 1) {
                System.out.print("Skipping invalid number: " + candidate + " ");
                continue;
            }
            for (int i = 1; i <= 10; i++) {
                System.out.print(candidate + " x " + i + " = " + (candidate * i));
                if (i < 10) {
                    System.out.print(" ");
                }
            }
            System.out.println();
            break;
        }
    }
}
