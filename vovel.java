import java.util.Scanner;

public class vovel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a alphabete value");
        char ch = sc.next().charAt(0);
        if (ch == 'a' ||ch == 'e' ||ch == 'i' ||ch == 'o' ||ch == 'u' ) {
           System.out.println("The characyer " +ch+"is a vowel");
           
        }
        else{
            System.out.println("The characyer " +ch+"is not a vowel");
        }
    }
    
}
