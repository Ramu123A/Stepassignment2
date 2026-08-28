package control_flow.assigment_problems;

/**
 * P3. Skip Multiples Printer Using Continue
 * Scenario: Loop 1 to 20, silently skip multiples of 3 using continue.
 */
public class SkipMultiplesPrinter {
    public static void printSkippingMultiplesOfThree() {
        boolean first = true;
        for (int i = 1; i <= 20; i++) {
            if (i % 3 == 0) {
                continue;
            }
            if (!first) {
                System.out.print(" ");
            }
            System.out.print(i);
            first = false;
        }
        System.out.println();
    }
}
