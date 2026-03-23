class Chapter6_8 {

    /*
    Write a method called displayLeaders that accepts any number of integers and displays all the
    LEADERS. An element is a leader if it is greater than all the elements to its right side. And the
    rightmost element is always a leader.
     */
    static void displayLeaders(int... numbers) { //variable argumennt
        if (numbers.length == 0) {
            System.out.println("No elements provided.");
            return;
        }

        System.out.print("The leaders are: ");
        
        // The rightmost element is always a leader
        int currentMax = numbers[numbers.length - 1];
        String result = currentMax + " ";

        // Scan from right to left
        for (int i = numbers.length - 2; i >= 0; i--) {
            if (numbers[i] > currentMax) {
                currentMax = numbers[i];
                // Prepending to maintain original order in output
                result = currentMax + " " + result;
            }
        }
        
        System.out.println(result);
    }

    public static void main(String[] args) {
        // Test Case 1: Standard list
        System.out.println("Test 1: 16, 17, 4, 3, 5, 2");
        displayLeaders(16, 17, 4, 3, 5, 2); 
        // Expected: 17 5 2

        // Test Case 2: Decreasing list
        System.out.println("\nTest 2: 10, 5, 2, 1");
        displayLeaders(10, 5, 2, 1); 
        // Expected: 10 5 2 1

        // Test Case 3: Increasing list
        System.out.println("\nTest 3: 1, 2, 3, 4, 10");
        displayLeaders(1, 2, 3, 4, 10); 
        // Expected: 10
    }
}