import java.util.Scanner;



public class number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many numbers do you want to add? ");
        int a = sc.nextInt();
    }
            
        }

        int sum = 0;
        
            System.out.println("Enter " + a + " numbers:");
        for (int i = 1; i <= a; i++) {
            
                
            
            System.out.print("Enter number " + i + ": ");
            int num = sc.nextInt();
            sum += num;
            
        }
        
            
        

        System.out.println("Total sum = " + sum);
        sc.close();
        
        
    }
}


       