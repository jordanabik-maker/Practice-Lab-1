import java.util.Scanner;

public class GradeConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Show language menu
        System.out.println("1. English");
        System.out.println("2. French");
        System.out.println("3. Spanish");
        System.out.println("4. Chinese");
        System.out.println("5. Japanese");
        System.out.println("6. Arabic");

        // Ask for language choice
        System.out.print("Choose language (1-6): ");
        int choice = input.nextInt();

        // Ask for grade in chosen language
        if (choice == 1) {
            System.out.print("Enter your grade (0-100): ");
        } else if (choice == 2) {
            System.out.print("Entrez votre note (0-100): ");
        } else if (choice == 3) {
            System.out.print("Ingrese su nota (0-100): ");
        } else if (choice == 4) {
            System.out.print("Enter grade in Chinese (0-100): ");
        } else if (choice == 5) {
            System.out.print("Enter grade in Japanese (0-100): ");
        } else if (choice == 6) {
            System.out.print("Enter grade in Arabic (0-100): ");
        } else {
            System.out.println("Wrong choice! Using English.");
            System.out.print("Enter your grade (0-100): ");
            choice = 1; // Set to English
        }

        // Get the grade
        int grade = input.nextInt();

        // Check if grade is valid
        if (grade < 0 || grade > 100) {
            System.out.println("Error! Grade must be 0-100.");
            input.close();
            return;
        }

        // Convert to letter grade
        String letter;
        if (grade >= 90) {
            letter = "A";
        } else if (grade >= 80) {
            letter = "B";
        } else if (grade >= 70) {
            letter = "C";
        } else if (grade >= 60) {
            letter = "D";
        } else {
            letter = "F";
        }

        // Show result in chosen language
        if (choice == 1) {
            System.out.println("Your grade is: " + letter);
        } else if (choice == 2) {
            System.out.println("Votre note est: " + letter);
        } else if (choice == 3) {
            System.out.println("Su nota es: " + letter);
        } else if (choice == 4) {
            System.out.println("Your Chinese grade is: " + letter);
        } else if (choice == 5) {
            System.out.println("Your Japanese grade is: " + letter);
        } else if (choice == 6) {
            System.out.println("Your Arabic grade is: " + letter);
        }

        // Close scanner
        input.close();
    }
}
