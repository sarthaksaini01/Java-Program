import java.util.Scanner;

public class condition{
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter a number:");
        int num=sc.nextInt();
         if (num % 5 == 0 || num % 3 == 0) {
System.out.println("the number is divisible by 5 or 3");
        }
        else {
            System.out.println("this not satisfy this condition ");
        }
        
    }

}