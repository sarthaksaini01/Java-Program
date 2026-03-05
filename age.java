import java.util.Scanner;

public class age {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Ram age :");
        int x=sc.nextInt();
         System.out.println("Enter Sham age :");
        int y=sc.nextInt();
         System.out.println("Enter Ajay age :");
        int z=sc.nextInt();
        if(x>y && x>z)
        {
            System.out.println("Ram is greater");
        }
        if(y>z)
        {
            System.out.println("Sham is greater");
        }
        else{
            System.out.println("Ajay is greater ");
        }

    }
    
}
