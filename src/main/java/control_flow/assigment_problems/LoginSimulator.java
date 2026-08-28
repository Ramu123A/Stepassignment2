package control_flow.assigment_problems;

/**
 * P2. Login Attempt Simulator With Break
 * Scenario: Up to 3 login attempts checking against correct code, early exit on match using break.
 */
public class LoginSimulator {
    public static void simulateLogin(String correctCode, String[] attempts) {
        boolean granted = false;
        for (int i = 0; i < attempts.length && i < 3; i++) {
            if (attempts[i].equals(correctCode)) {
                System.out.println("Access granted on attempt " + (i + 1));
                granted = true;
                break;
            }
        }
        if (!granted) {
            System.out.println("Access denied — all attempts used");
        }
    }
}
