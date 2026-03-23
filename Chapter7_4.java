import java.util.ArrayList;
import java.util.Scanner;

public class  Chapter7_4 {

    /*
     * This program generates a random addition question.
     * The user must keep answering until correct.
     * It also prevents duplicate answers.
     */
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in); // Input object

        ArrayList<Integer> answers = new ArrayList<>(); // Store previous answers

        // Generate two random numbers (0–9)
        int a = (int)(Math.random() * 10);
        int b = (int)(Math.random() * 10);

        while (true) {

            // Ask question
            System.out.print("What is " + a + " + " + b + "? ");

            int ans = sc.nextInt(); // Read answer

            // Check if answer already entered
            if (answers.contains(ans)) {
                System.out.println("You already entered " + ans);
            } else {
                answers.add(ans); // Store new answer
            }

            // Check if answer is correct
            if (ans == a + b) {
                System.out.println("You got it!");
                break; // Exit loop
            } else {
                System.out.println("Wrong answer? Try again.");
            }
        }
        sc.close();
    }
}