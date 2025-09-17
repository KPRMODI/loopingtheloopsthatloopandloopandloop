import java.time.LocalDate;
import java.util.Scanner;

public class menurepitition {
    public static Scanner scanner = new Scanner(System.in);

    public static int getIntInput(String prompt) {
        System.out.print(prompt); //Gets int input
        return scanner.nextInt();
    }

    public static void main(String[] args){
        do {
            int userinput = getIntInput("Hello! Type 1 for a greet, Type 2 for the current date, Type 3 for a fun fact, and Type 4 to exit!: " );
            // Gets input
            switch (userinput) {
                case 1 -> // greeting
                    System.out.println("Hello, nice to meet you!");
                case 2 -> {
                    // time
                    LocalDate currenttime = LocalDate.now(); // Creates the time variable
                    System.out.println("The current time is: " + currenttime);
                }
                case 3 -> // fun fact
                    System.out.println("Did you know cucumbers are green?");
                case 4 -> {
                    System.out.println("Exiting...");
                    break;
                }
                default -> {
                }
            }
        } while (true);
    }
}