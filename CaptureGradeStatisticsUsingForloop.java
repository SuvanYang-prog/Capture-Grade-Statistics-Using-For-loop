import java.util.Scanner;

public class GradeStatistics {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        float[] grades = new float[10];
        float sum = 0;
        float max = Float.MIN_VALUE;
        float min = Float.MAX_VALUE;

        System.out.println("Enter 10 grades (0 to 100):");

        for (int i = 0; i < grades.length; i++) {
            while (true) {
                System.out.print("Grade " + (i + 1) + ": ");
                if (scanner.hasNextFloat()) {
                    float grade = scanner.nextFloat();
                    if (grade >= 0 && grade <= 100) {
                        grades[i] = grade;
                        sum += grade;
                        if (grade > max) max = grade;
                        if (grade < min) min = grade;
                        break;
                    } else {
                        System.out.println("Grade must be between 0 and 100. Try again.");
                    }
                } else {
                    System.out.println("Invalid input. Please enter a number.");
                    scanner.next(); // clear invalid input
                }
            }
        }

        float average = sum / grades.length;
        System.out.printf("\nAverage grade: %.2f\n", average);
        System.out.printf("Maximum grade: %.2f\n", max);
        System.out.printf("Minimum grade: %.2f\n", min);

        scanner.close();
    }
}
