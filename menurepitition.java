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
        int userinput = getIntInput("Hello! Type 1 for a greet, Type 2 for the current date, and Type 3 to exit!: " );
        // Gets input
        if (userinput == 1) { // greeting to the user
            System.out.println("Hello, nice to meet you!");
            }
        else if (userinput == 2){ // time
            LocalDate currenttime = LocalDate.now(); // Creates a date object of today
            System.out.println("The current time is: " + currenttime);
            }

        else if (userinput == 3){ // ends loop
            System.out.println("Exiting...");
            break;
            }
        } 
        while (true); //While true, but breaks if 3 is entered
    }
}