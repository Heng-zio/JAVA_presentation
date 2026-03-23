import java.util.ArrayList;
import java.util.Scanner;

public class Chapter7_3 {

    /*
     * This program reads integers from the user until 0 is entered.
     * It stores only unique values (no duplicates allowed).
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // Create Scanner for user input

        ArrayList<Integer> list = new ArrayList<>(); // Create empty ArrayList

        int num; // Variable to store input number
        while (true) { // Infinite loop
            
            System.out.print("Enter the number (input 0 for close ): ");
            num = sc.nextInt(); // Read number from user

            if (num == 0) break; // Stop if user enters 0

            // Check if number is NOT already in the list
            if (!list.contains(num)) {

                list.add(num); // Add number if it is unique
            }
        }
        
        // Print final list (no duplicates)
        System.out.println(list);
        
        sc.close();
    }
}