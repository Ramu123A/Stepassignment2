package control_flow.assigment_problems;

/**
 * P1. Voting Eligibility Checker
 * Scenario: SRM's student council election desk needs a one-line check at the registration table.
 */
public class VotingEligibilityChecker {
    public static void checkVotingEligibility(int age) {
        if (age >= 18) {
            System.out.println("Eligible to vote");
        } else {
            System.out.println("Not eligible to vote");
        }
    }
}
