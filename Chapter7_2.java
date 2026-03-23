import java.util.ArrayList;   // Import ArrayList class
import java.util.Arrays;      // Import Arrays class for easy initialization

public class Chapter7_2 {

    /*
     * Method: zip
     * ----------------------------------------
     * This method combines two 2D ArrayLists row by row.
     * Each row from list1 is merged with the corresponding row from list2.
     *
     * Example:
     * list1 = [[1,3], [5,7], [9,11]]
     * list2 = [[2,4], [6,8], [10,12,14]]
     *
     * Result:
     * [[1,3,2,4], [5,7,6,8], [9,11,10,12,14]]
     */
    public static ArrayList<ArrayList<Integer>> zip(
            ArrayList<ArrayList<Integer>> list1,
            ArrayList<ArrayList<Integer>> list2) {

        // Create a new ArrayList to store the final result
        ArrayList<ArrayList<Integer>> result = new ArrayList<>();

        // Find the minimum size to avoid IndexOutOfBoundsException
        int minSize = Math.min(list1.size(), list2.size());

        // Loop through each row up to the smaller list size
        for (int i = 0; i < minSize; i++) {

            // Create a temporary ArrayList to store merged row
            ArrayList<Integer> temp = new ArrayList<>();

            // Add all elements from list1 row at index i
            temp.addAll(list1.get(i));

            // Add all elements from list2 row at index i
            temp.addAll(list2.get(i));

            // Add the merged row into the result list
            result.add(temp);
        }

        // Return the final zipped 2D ArrayList
        return result;
    }

    /*
     * main() method
     * ----------------------------------------
     * This is the starting point of the program.
     * It is used to test the zip() method.
     */
    public static void main(String[] args) {

        // Create first 2D ArrayList (list1)
        ArrayList<ArrayList<Integer>> list1 = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(1, 3)),   // Row 0
                        new ArrayList<>(Arrays.asList(5, 7)),   // Row 1
                        new ArrayList<>(Arrays.asList(9, 11))   // Row 2
                )
        );

        // Create second 2D ArrayList (list2)
        ArrayList<ArrayList<Integer>> list2 = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(2, 4)),        // Row 0
                        new ArrayList<>(Arrays.asList(6, 8)),        // Row 1
                        new ArrayList<>(Arrays.asList(10, 12, 14))   // Row 2
                )
        );

        // Call the zip() method and store the result
        ArrayList<ArrayList<Integer>> result = zip(list1, list2);

        // Display the original lists
        System.out.println("List 1: " + list1);
        System.out.println("List 2: " + list2);

        // Display the zipped result
        System.out.println("Zipped List: " + result);
    }
}