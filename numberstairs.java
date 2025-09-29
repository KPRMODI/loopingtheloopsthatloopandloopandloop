public class numberstairs {

    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) { // For a number less than or equal to 10, increase by i by 1 each time

            for (int r = 1; r <= i; r++) { //The second nested for loop, which checks if r is less than i, if so it adds 1
                System.out.print(r); //prints out all instances of r being less than i
            }
            System.out.println(); // Seperates the line because of the second nested if statement print
        }
    }
}