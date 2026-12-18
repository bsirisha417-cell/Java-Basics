import java.util.Scanner;
public class StudentGrade {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your grade : ");
        int grade = scanner.nextInt();

        if (grade >= 90) {
            System.out.println("You received an A.");
        } else if (grade >= 80) {
            System.out.println("You received a B.");
        } else if (grade >= 70) {
            System.out.println("You received a C.");
        } else if (grade >= 60) {
            System.out.println("You received a D.");
        } else {
            System.out.println("You received an F.");
        }

        scanner.close();
    }
}
