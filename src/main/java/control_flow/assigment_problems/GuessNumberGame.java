package control_flow.assigment_problems;

/**
 * P5. Guess the Number Game
 * Scenario: Guess secret number with max tries, providing Too high / Too low hints.
 */
public class GuessNumberGame {
    public static void guessTheNumber(int secretNumber, int maxTries, int[] guesses) {
        int tryCounter = 0;
        boolean guessed = false;
        while (tryCounter < maxTries && tryCounter < guesses.length && !guessed) {
            int currentGuess = guesses[tryCounter];
            if (currentGuess > secretNumber) {
                System.out.print("Too high ");
            } else if (currentGuess < secretNumber) {
                System.out.print("Too low ");
            } else {
                System.out.print("Correct! You guessed it");
                guessed = true;
                break;
            }
            tryCounter++;
        }
        if (!guessed) {
            System.out.print("Out of tries — the number was " + secretNumber);
        }
        System.out.println();
    }
}
