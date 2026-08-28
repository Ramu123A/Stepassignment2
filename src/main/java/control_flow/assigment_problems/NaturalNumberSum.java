package control_flow.assigment_problems;

/**
 * P4. Sum of Natural Numbers Using a While Loop
 * Scenario: Mental-math practice tool calculating sum of 1 to N using a while loop.
 */
public class NaturalNumberSum {
    public static void sumOfNaturalNumbers(int n) {
        int sum = 0;
        int counter = 1;
        while (counter <= n) {
            sum += counter;
            counter++;
        }
        System.out.println("Sum of numbers from 1 to " + n + " = " + sum);
    }
}
