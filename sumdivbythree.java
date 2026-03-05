import java.util.Scanner;

public class sumdivbythree {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int sum=a+b;
        System.out.println("the sum is:"+sum);
        if (sum%3==0) {
            System.out.println("the sum is divisible by 3");
            
        }
        else{
            System.out.println("the sum is not divisible by three");
        }
        
    }
}