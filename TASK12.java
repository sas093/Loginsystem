package jdbc;

import java.util.ArrayList;
import java.util.Scanner;

public class TASK12 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> studentData = new ArrayList<>();
        studentData.add("Ram");
        studentData.add("Sita");

        System.out.println("Who are you?");
        System.out.println("1. Admin");
        System.out.println("2. Student");
        System.out.print("Enter your choice: ");
        int user = sc.nextInt();

        if (user == 1) {

            System.out.println("\nAdmin Options:");
            System.out.println("1. Add Data");
            System.out.println("2. View Data");
            System.out.print("Enter your choice: ");
            int adminChoice = sc.nextInt();
            sc.nextLine(); // buffer clear

            if (adminChoice == 1) {
                System.out.print("Enter student name: ");
                String data = sc.nextLine();
                studentData.add(data);
                System.out.println("Data added successfully!");

            } else if (adminChoice == 2) {

                System.out.println("\nStudent Data:");
                for (String s : studentData) {
                    System.out.println(s);
                }

            } else {
                System.out.println("Invalid option");
            }

        } else if (user == 2) {

            System.out.println("\nStudent Data:");
            for (String s : studentData) {
                System.out.println(s);
            }

        } else {
            System.out.println("Invalid user");
        }

        sc.close();
    }
}
