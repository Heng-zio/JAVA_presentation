
import java.util.ArrayList;
import java.util.Arrays;

public class Chapter7_7 {

    /*
     * Method: locateSmallest
     * Finds the smallest element in a 2D ArrayList
     * Returns its position as [row, column]
     */
    public static ArrayList<Integer> locateSmallest(ArrayList<ArrayList<Double>> list) {

        int row = 0; // Store row index
        int col = 0; // Store column index

        // Assume first element is smallest
        double min = list.get(0).get(0);

        // Loop through rows (row 3 x coloum 4)
        for (int i = 0; i < list.size(); i++) {

            // Loop through columns
            for (int j = 0; j < list.get(i).size(); j++) {

                // Compare current value with minimum
                if (list.get(i).get(j) < min) {

                    min = list.get(i).get(j); // Update min
                    row = i; // Update row index
                    col = j; // Update column index
                }
            }
        }

        // Store result in ArrayList
        ArrayList<Integer> result = new ArrayList<>();
        result.add(row);
        result.add(col);

        return result;
    }

    public static void main(String[] args) {

        // Create 2D ArrayList
        ArrayList<ArrayList<Double>> list = new ArrayList<>(
                Arrays.asList(
                        new ArrayList<>(Arrays.asList(120.5, 150.2, 180.3, 199.9)),
                        new ArrayList<>(Arrays.asList(130.1, 110.0, 170.5, 160.6)),
                        new ArrayList<>(Arrays.asList(140.2, 135.5, 125.5, 155.8))
                )
        );

        // Call method
        ArrayList<Integer> pos = locateSmallest(list);

        // Display result
        System.out.println("Smallest at row: " + pos.get(0) +
                           ", column: " + pos.get(1));
    }
}