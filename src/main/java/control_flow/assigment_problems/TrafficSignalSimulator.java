package control_flow.assigment_problems;

/**
 * P3. Traffic Signal Simulator
 * Scenario: Cycle traffic signal through Red, Green, Yellow using for loop, switch, and modulus operator.
 */
public class TrafficSignalSimulator {
    public static void simulateTrafficSignal(int cycles) {
        int stateIndex = 0;
        for (int i = 0; i < cycles; i++) {
            switch (stateIndex) {
                case 0:
                    System.out.print("Red - Stop");
                    break;
                case 1:
                    System.out.print("Green - Go");
                    break;
                case 2:
                    System.out.print("Yellow - Prepare to stop");
                    break;
            }
            stateIndex = (stateIndex + 1) % 3;
            if (i < cycles - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
