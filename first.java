import java.util.Scanner; // Importing Scanner class

class First { // Class name should start with an uppercase letter (Java convention)
    public static void main(String args[]) {
        int a;
        System.out.println("Enter number");

        Scanner s = new Scanner(System.in); // Creating Scanner object
        a = s.nextInt(); // Taking user input
        System.out.println("You entered: " + a); // Displaying output

        s.close(); // Closing the scanner to prevent resource leaks
    }
}
