package control_flow.assigment_problems;

/**
 * P1. Grade Classifier With Logical Operators
 * Scenario: Check attendance eligibility (>= 75) and marks (>= 40) using logical AND (&&).
 */
public class GradeClassifier {
    public static void classifyWithAttendance(int marks, int attendance) {
        if (attendance >= 75 && marks >= 40) {
            if (marks >= 90) {
                System.out.println("Grade: A");
            } else if (marks >= 75) {
                System.out.println("Grade: B");
            } else if (marks >= 60) {
                System.out.println("Grade: C");
            } else {
                System.out.println("Grade: D");
            }
        } else {
            System.out.println("Detained");
        }
    }
}
