package realm;

import java.util.Scanner;

public class RuneReader {
    private Scanner input = new Scanner(System.in);

    // One scanner for every menu. Invalid input never consumes a turn.
    public int choose(int min, int max) {
        while(true) {
            System.out.print("  Enter choice: ");
            if(!input.hasNextLine()) {
                System.out.println("\nThe realm is closing. Farewell!");
                System.exit(0);
            }
            String text = input.nextLine().trim();
            try {
                int choice = Integer.parseInt(text);
                if(choice >= min && choice <= max) {
                    return choice;
                }
            }
            catch(NumberFormatException e) {
                // Display the same helpful message for non-numbers.
            }
            System.out.printf("  Please enter a whole number from %d to %d.%n", min, max);
        } // while
    } // choose()
} // class
