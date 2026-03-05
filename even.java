import java.util.Scanner;

public class even {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a num:");
        int a=sc.nextInt();
        // for(int i=0;i<=a;i++){
            if (a%2==0) {
                System.out.println("even");
                
            }
            else{
                System.out.println("odd");
            // }
        
            
        }
    }
    
}
