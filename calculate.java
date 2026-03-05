import java.util.Scanner;

public class calculate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int marks1 , marks2 , marks3 , marks4 , marks5;
        double percentage;

        System.out.println("Enter Marks for subject1: ");
        marks1 = sc.nextInt();
        
        
        System.out.println("Enter Marks for subject2: ");
        marks2 = sc.nextInt();

        System.out.println("Enter Marks for subject3: ");
        marks3 = sc.nextInt();

        System.out.println("Enter Marks for subject4: ");
        marks4 = sc.nextInt();

        System.out.println("Enter Marks for subject5: ");
        marks5 = sc.nextInt();

        int totalmarks = marks1 + marks2 + marks3 + marks4 + marks5;

        percentage = (totalmarks / 500.0)*100;

        System.out.println("Total Marks:"+ totalmarks +"/500");
        System.out.println("percentage:"+ percentage +"%");
        


    
    }
    
}
