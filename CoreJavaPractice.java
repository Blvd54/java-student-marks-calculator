
package corejavapractice;

import java.util.InputMismatchException;
import java.util.Scanner;

public class CoreJavaPractice {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            // NAME VALIDATION
            String name;

            while (true) {
                System.out.println("Enter your name:");
                name = sc.nextLine();

                if (name.matches("[a-zA-Z ]+") && !name.trim().isEmpty()) {
                    break;
                } else {
                    System.out.println("Invalid name! Enter letters only.");
                }
            }

            // MARKS VALIDATION
            int marks;

            while (true) {
                try {
                    System.out.println("Enter your marks:");
                    marks = sc.nextInt();

                    if (marks < 0 || marks > 100) {
                        System.out.println("Invalid marks! Enter between 0 and 100.");
                    } else {
                        break;
                    }

                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Enter numbers only.");
                    sc.nextLine();
                }
            }

            // SUBJECT VALIDATION
            int module;

            while (true) {
                try {
                    System.out.println("How many subjects do you have?");
                    module = sc.nextInt();

                    if (module <= 0) {
                        System.out.println("Invalid number! Subjects must be greater than zero.");
                    } else {
                        break;
                    }

                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Enter a whole number.");
                    sc.nextLine();
                }
            }

            // CALCULATE AVERAGE
            double results = (double) marks / module;

            System.out.println("\n----- STUDENT RESULTS -----");
            System.out.println("Student name: " + name);
            System.out.println("Marks: " + marks);
            System.out.println("Subjects: " + module);
            System.out.println("Your average is: " + results);

        }
        catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        }
        finally {
            System.out.println("Thank you for using the marks calculator.");
            sc.close();
        }
    }
}
