import java.util.Scanner;

public class Marks {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        int[] marks = new int[n];
        int i = 0;

        // Using while loop to take marks
        System.out.println("Enter marks for each subject:");
        while (i < n) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
            i++;
        }

        int total = 0;
        i = 0;

        // Using while loop to calculate total
        while (i < n) {
            total += marks[i];
            i++;
        }

        double average = total / (double) n;

        // Grade calculation using switch
        char grade;

        if (average >= 90)
            grade = 'A';
        else if (average >= 75)
            grade = 'B';
        else if (average >= 60)
            grade = 'C';
        else if (average >= 40)
            grade = 'D';
        else
            grade = 'F';

        System.out.println("\nTotal Marks   : " + total);
        System.out.println("Average Marks: " + average);

        switch (grade) {
            case 'A':
                System.out.println("Grade: A (Excellent)");
                break;
            case 'B':
                System.out.println("Grade: B (Very Good)");
                break;
            case 'C':
                System.out.println("Grade: C (Good)");
                break;
            case 'D':
                System.out.println("Grade: D (Pass)");
                break;
            case 'F':
                System.out.println("Grade: F (Fail)");
                break;
            default:
                System.out.println("Invalid Grade");
        }

        sc.close();
    }
}
