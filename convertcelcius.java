import java.util.Scanner;

public class convertcelcius {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a Fahrenheit value:");
        double a=sc.nextInt();
        double c = (5.0/9)*(a-32);

        System.out.println("celcius conversion is:"+c);
    }
    
}
