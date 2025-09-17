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

        if (userinput == 1) {
            System.out.println("Hello, nice to meet you!");
            }
        else if (userinput == 2){
            LocalDate currenttime = LocalDate.now(); // Create a date object
            System.out.println("The current time is: " + currenttime);
            }

        else if (userinput == 3){
            System.out.println("Did you know cucumbers are green?");
        }

        else if (userinput == 4){
            System.out.println("Exiting...");
            break;
            }
        } 
        while (true);
    }
}