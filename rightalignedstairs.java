import java.util.Scanner;

public class rightalignedstairs {
    public static Scanner scanner = new Scanner(System.in);

    public static int getIntInput(String prompt) {
        System.out.print(prompt); //Gets int input
        return scanner.nextInt();
    }

        public static String getInput(String prompt) {
        System.out.print(prompt); //Gets char input
        return scanner.nextLine();
    }

    public static void main(String[] args){
        char Character = getInput("Enter a character: ").charAt(0); // Char input
        int Levels = getIntInput("Enter the number of levels you want: "); // Levels input

        for (int i = 1; i <= Levels; i++) { // When i is less than levels then increment by 1 and go to the next for loop
            
            for (int spaces = Levels; spaces >= i; spaces--) { // Spaces is levels, and whenever it is greater than i it will print a space and decrement by 1.
                System.out.print(" "); // Prints space
            }

            for (int x = 1; x <= i; x++) { //Whenever x is less than or equal to i, increment and print a character
                System.out.print(Character); //Print the users character
            }

         System.out.println(); // Makes a new line to concatenate all of the foor loop print statements  
        }
    }
}