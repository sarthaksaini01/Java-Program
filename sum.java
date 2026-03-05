import java.util.Scanner;

class sum{
    public static void main(String[] args) {
        
        
        //Question 1
        //int num = 23;
        //int num2 = 44;
        //int num3 = 12;
        //int sum = num + num2 + num3;
        //System.out.println(sum);

        //Question2
        //Scanner sc = new Scanner(System.in);
        //float subject1= 33;
        //float subject2= 43;
        //float subject3= 23;
        //float cgpa = (subject1 + subject2 + subject3)/30;
        //System.out.println(cgpa);


        //Question3
        //System.out.println("What is your name");
        //Scanner sc = new Scanner(System.in);
        //String name = sc.next();
        //System.out.println("Ram Ram "+ name+"Kya hal hai bhai"); 

        //Question4
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the distance in kilometer: ");
        Float kilometer = sc.nextFloat();

        Float meter = kilometer * 1000;

        System.out.println(kilometer+"kilometer is equal to:"+ meter +"meter.");
    }
}