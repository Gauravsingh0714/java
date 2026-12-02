import java.util.ArrayList;
import java.util.Scanner;

public class studentMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Double> marksList = new ArrayList<>();

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Error: Number of students must be greater than 0.");
            sc.close();
            return;
        }

        for (int i = 1; i <= n; i++) {
            System.out.print("Enter marks for student " + i + ": ");
            double marks = sc.nextDouble();
            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks! Please enter between 0 and 100.");
                i--;
                continue;
            }
            marksList.add(marks);
        }

        double highest = marksList.get(0);
        double lowest = marksList.get(0);
        double sum = 0;

        for (double m : marksList) {
            if (m > highest) {
                highest = m;
            }
            if (m < lowest) {
                lowest = m;
            }
            sum += m;
        }

        double average = sum / marksList.size();

        System.out.println("\n--- Marks Summary ---");
        System.out.println("All Marks: " + marksList);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest Marks: " + lowest);
        System.out.printf("Average Marks: %.2f\n", average);

        sc.close();
    }
}
