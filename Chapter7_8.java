
import java.util.ArrayList;
import java.util.Scanner;

public class Chapter7_8 {

    /*
     * Method: max
     * Returns the largest value in the ArrayList
     * Returns null if list is empty
     */
    static Integer max(ArrayList<Integer> list) {

        // Check if list is null or empty
        if (list == null || list.size() == 0) {
            return null;
        }

        // Assume first element is maximum
        int max = list.get(0);

        // Loop through elements
        for (int num : list) {

            // Compare and update max
            if (num > max) {
                max = num;
            }
        }

        return max; // Return largest value
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("Enter numbers (0 to stop):");

        while (true) {

            int num = sc.nextInt();

            if (num == 0) break;

            list.add(num);
        }

        // Call max method
        Integer result = max(list);

        // Display result
        System.out.println("Maximum value: " + result);
        sc.close();
    }
}