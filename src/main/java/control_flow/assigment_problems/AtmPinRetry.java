package control_flow.assigment_problems;

/**
 * P2. ATM PIN Retry System
 * Scenario: ATM kiosk giving up to 3 tries using a while loop, boolean flag, and break.
 */
public class AtmPinRetry {
    public static void atmPinRetry(String correctPin, String[] attempts) {
        int attemptCounter = 0;
        boolean success = false;
        while (attemptCounter < attempts.length && attemptCounter < 3 && !success) {
            if (attempts[attemptCounter].equals(correctPin)) {
                success = true;
                System.out.println("PIN accepted");
                break;
            }
            attemptCounter++;
        }
        if (!success) {
            System.out.println("Card blocked — too many incorrect attempts");
        }
    }
}
