import java.util.ArrayList; // Import ArrayList class from java.util package

public class Chapter7_1 {

    /*
     * Method: rotateRight
     * This method rotates the ArrayList to the right by 2 positions.
     * Example:
     * Input:  [1, 3, 5, 7]
     * Output: [5, 7, 1, 3]
     */
    public static void rotateRight(ArrayList<Integer> list) { //method to use to rotateRight

        int n = list.size(); // Get the number of elements in the list

        // If the list is empty, do nothing
        if (n == 0) return;

        // Repeat rotation 2 times
        for (int i = 0; i < 2; i++) {

            // Remove the last element from the list
            int last = list.remove(n - 1);

            // Insert the removed element at the beginning (index 0)
            list.add(0, last);
        }
    }

    public static void main(String[] args) {

        // Create an ArrayList of Integer type
        ArrayList<Integer> list = new ArrayList<>();

        // Add elements to the list
        list.add(1);
        list.add(3);
        list.add(5);
        list.add(7);
        System.out.println("Before rotates the ArrayList to the right by 2 positions: " + list);
        // Call the rotateRight method
        rotateRight(list);

        // Print the updated list
        System.out.println("After rotates the ArrayList to the right by 2 positions: " + list);
    }
}