package control_flow.assigment_problems;

/**
 * P2. Positive, Negative, or Zero Classifier
 * Scenario: A basic calculator utility labels a number as positive, negative, or zero.
 */
public class NumberClassifier {
    public static void classifyNumber(int number) {
        if (number > 0) {
            System.out.println("Positive");
        } else if (number < 0) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero");
        }
    }
}
