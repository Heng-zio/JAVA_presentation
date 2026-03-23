import java.util.ArrayList;
import java.util.Scanner;

public class Chapter7_9 {

    /*
     * Method: removeDuplicate
     * Removes duplicate values from the ArrayList
     * Keeps only first occurrence
     */
    static void removeDuplicate(ArrayList<Integer> list) {

        // Create temporary list
        ArrayList<Integer> temp = new ArrayList<>();

        // Loop through original list
        for (int num : list) {

            // Add only if not already in temp
            if (!temp.contains(num)) {
                temp.add(num);
            }
        }

        // Clear original list
        list.clear();

        // Copy unique elements back
        list.addAll(temp);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("Enter 10 integers:");

        // Input 10 numbers
        for (int i = 0; i < 10; i++) {
            list.add(sc.nextInt());
        }

        // Remove duplicates
        removeDuplicate(list);

        // Display result
        System.out.println("Distinct values: " + list);
        sc.close();
    }
}