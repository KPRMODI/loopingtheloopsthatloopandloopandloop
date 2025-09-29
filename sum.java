import java.util.Scanner;

public class sum {
    public static Scanner scanner = new Scanner(System.in);

    public static int getIntInput(String prompt) {
        System.out.print(prompt); //Gets input
        return scanner.nextInt(); 
    }

    public static void main(String[] args){
        int sum = 0; // defines original sum
        while (true) { //while true always run
        int value = getIntInput("Enter an amount of money, enter 0 to quit: "); // input
        sum += value; // adds to variable
        if (value == 0) {
            System.out.print("Your final sum is: " + sum);
            break; // breaks if user enters 0 
            }
        }
    }
}