package control_flow.assigment_problems;

/**
 * Test Runner executing sample test cases for all 15 Java Control Flow problems.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("   LEVEL 1 PROBLEMS");
        System.out.println("==================================================");

        System.out.println("\n--- P1. Voting Eligibility Checker ---");
        System.out.print("age = 20: ");
        VotingEligibilityChecker.checkVotingEligibility(20);
        System.out.print("age = 16: ");
        VotingEligibilityChecker.checkVotingEligibility(16);

        System.out.println("\n--- P2. Positive, Negative, or Zero Classifier ---");
        System.out.print("number = 15: ");
        NumberClassifier.classifyNumber(15);
        System.out.print("number = -4: ");
        NumberClassifier.classifyNumber(-4);
        System.out.print("number = 0: ");
        NumberClassifier.classifyNumber(0);

        System.out.println("\n--- P3. Print Numbers 1 to N ---");
        System.out.print("n = 5: ");
        PrintNumbers.printNumbersUpToN(5);

        System.out.println("\n--- P4. Sum of Natural Numbers Using a While Loop ---");
        System.out.print("n = 5: ");
        NaturalNumberSum.sumOfNaturalNumbers(5);

        System.out.println("\n--- P5. Day Name From Number ---");
        System.out.print("dayNumber = 3: ");
        DayNamePrinter.printDayName(3);
        System.out.print("dayNumber = 9: ");
        DayNamePrinter.printDayName(9);


        System.out.println("\n==================================================");
        System.out.println("   LEVEL 2 PROBLEMS");
        System.out.println("==================================================");

        System.out.println("\n--- P1. Grade Classifier With Logical Operators ---");
        System.out.print("marks = 82, attendance = 80: ");
        GradeClassifier.classifyWithAttendance(82, 80);
        System.out.print("marks = 91, attendance = 60: ");
        GradeClassifier.classifyWithAttendance(91, 60);

        System.out.println("\n--- P2. Login Attempt Simulator With Break ---");
        System.out.print("correctCode = \"1234\", attempts = {\"0000\", \"1234\", \"9999\"}: ");
        LoginSimulator.simulateLogin("1234", new String[]{"0000", "1234", "9999"});
        System.out.print("correctCode = \"1234\", attempts = {\"1111\", \"2222\", \"3333\"}: ");
        LoginSimulator.simulateLogin("1234", new String[]{"1111", "2222", "3333"});

        System.out.println("\n--- P3. Skip Multiples Printer Using Continue ---");
        System.out.print("(loop from 1 to 20): ");
        SkipMultiplesPrinter.printSkippingMultiplesOfThree();

        System.out.println("\n--- P4. Menu-Driven Calculator Using Switch ---");
        System.out.print("a = 10, b = 4, operator = '+': ");
        Calculator.calculate(10, 4, '+');
        System.out.print("a = 10, b = 0, operator = '/': ");
        Calculator.calculate(10, 0, '/');
        System.out.print("a = 10, b = 4, operator = '%': ");
        Calculator.calculate(10, 4, '%');

        System.out.println("\n--- P5. Prime Number Checker ---");
        System.out.print("number = 17: ");
        PrimeChecker.checkPrime(17);
        System.out.print("number = 18: ");
        PrimeChecker.checkPrime(18);


        System.out.println("\n==================================================");
        System.out.println("   LEVEL 3 PROBLEMS");
        System.out.println("==================================================");

        System.out.println("\n--- P1. Number Pyramid Pattern Printer ---");
        System.out.println("n = 4:");
        NumberPyramidPrinter.printNumberPyramid(4);

        System.out.println("\n--- P2. ATM PIN Retry System ---");
        System.out.print("correctPin = \"4821\", attempts = {\"1111\", \"4821\"}: ");
        AtmPinRetry.atmPinRetry("4821", new String[]{"1111", "4821"});
        System.out.print("correctPin = \"4821\", attempts = {\"1111\", \"2222\", \"3333\"}: ");
        AtmPinRetry.atmPinRetry("4821", new String[]{"1111", "2222", "3333"});

        System.out.println("\n--- P3. Traffic Signal Simulator ---");
        System.out.print("cycles = 3: ");
        TrafficSignalSimulator.simulateTrafficSignal(3);

        System.out.println("\n--- P4. Multiplication Table Generator With Input Validation ---");
        System.out.print("candidates = {-3, 0, 7, 9}: ");
        MultiplicationTableGenerator.generateFirstValidTable(new int[]{-3, 0, 7, 9});

        System.out.println("\n--- P5. Guess the Number Game ---");
        System.out.print("secretNumber = 42, maxTries = 4, guesses = {20, 60, 42}: ");
        GuessNumberGame.guessTheNumber(42, 4, new int[]{20, 60, 42});
        System.out.print("secretNumber = 42, maxTries = 2, guesses = {10, 15}: ");
        GuessNumberGame.guessTheNumber(42, 2, new int[]{10, 15});
    }
}
