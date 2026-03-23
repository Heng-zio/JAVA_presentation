
import java.util.ArrayList;
import java.util.Scanner;

public class Chapter7_5 {

    /*
     * This program collects names of people invited to a party.
     * First, it asks for 3 names, then allows adding more until user says "no".
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<String> names = new ArrayList<>(); //store name

        // Ask for first 3 names
        for (int i = 0; i < 3; i++) {
            System.out.print("Input the name: ");
            names.add(sc.next());
        }

        // Keep asking if user wants to add more
        while (true) {

            System.out.print("Add more? (yes/no): ");
            String choice = sc.next();

            // Stop if user says no
            if (choice.equalsIgnoreCase("no")) {
                break;
            }

            // Otherwise add new name
            System.out.print("Enter name: ");
            names.add(sc.next());
        }

        // Display total number of invited people
        System.out.println("Total invited: " + names.size());

        // Print all names 
        for (String n : names) {
            System.out.println(n);
        }
        sc.close();
    }
}