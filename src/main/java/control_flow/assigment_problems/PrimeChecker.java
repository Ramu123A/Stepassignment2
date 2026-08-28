package control_flow.assigment_problems;

/**
 * P5. Prime Number Checker
 * Scenario: Check whether integer > 1 is prime using boolean flag and break optimization.
 */
public class PrimeChecker {
    public static void checkPrime(int number) {
        boolean isPrime = true;
        for (int i = 2; i <= number / 2; i++) {
            if (number % i == 0) {
                isPrime = false;
                break;
            }
        }
        if (isPrime) {
            System.out.println("Prime");
        } else {
            System.out.println("Not Prime");
        }
    }
}
