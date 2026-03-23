import java.util.ArrayList;
import java.util.Scanner;

public class Chapter7_10 {

    /*
     * This program:
     * 1. Creates an n x n matrix using ArrayList
     * 2. Fills it with random 0s and 1s
     * 3. Finds the row with the most 1s
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Ask user for size
        System.out.print("Enter size n: ");
        int n = sc.nextInt();

        // Create 2D ArrayList
        ArrayList<ArrayList<Integer>> matrix = new ArrayList<>();

        // Fill matrix with random 0 and 1
        for (int i = 0; i < n; i++) {

            ArrayList<Integer> row = new ArrayList<>();

            for (int j = 0; j < n; j++) {

                int value = (int)(Math.random() * 2); // 0 or 1
                row.add(value);
            }

            matrix.add(row);
        }

        // Display matrix
        System.out.println("Matrix:");
        for (ArrayList<Integer> row : matrix) {
            System.out.println(row);
        }

        int maxRow = 0;   // Row index with most 1s
        int maxCount = 0; // Maximum number of 1s

        // Loop through rows
        for (int i = 0; i < n; i++) {

            int count = 0;

            // Count number of 1s in row
            for (int val : matrix.get(i)) {
                if (val == 1) count++;
            }

            // Update max row if needed
            if (count > maxCount) {
                maxCount = count;
                maxRow = i;
            }
        }

        // Display result
        System.out.println("Row with most 1s: " + maxRow);
        sc.close();
    }
}