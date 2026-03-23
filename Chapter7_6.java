import java.util.ArrayList;

public class Chapter7_6 {

    /*
     * This program:
     * 1. Generates 10 random numbers between 1 and 10
     * 2. Stores them in an ArrayList
     * 3. Finds which numbers from 1–10 are missing
     */
    public static void main(String[] args) {

        // Create an ArrayList to store random numbers
        ArrayList<Integer> list = new ArrayList<>();

        // Generate 10 random numbers (range 1–10)
        for (int i = 0; i < 10; i++) {

            // Math.random() generates number from 0.0 to 0.9
            // Multiply by 10 → 0 to 9, then +1 → 1 to 10
            int num = (int)(Math.random() * 10) + 1;

            list.add(num); // Add number to list
        }

        // Display the generated list
        System.out.println("Random ArrayList: " + list);

        // Check numbers from 1 to 10
        System.out.print("Missing numbers: ");
        for (int i = 1; i <= 10; i++) {
            
            // If list does NOT contain i, it is missing
            if (!list.contains(i)) {
                System.out.print(i + " ");
            }
        }
    }
}