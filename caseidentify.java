import java.util.Scanner;

public class caseidentify {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a numb:");
        int a = sc.nextInt();
        
        
//        
String word;
switch (a) {
    case 10:
    case 11:
    case 12:
    case 1:
    System.out.println("SUMMER");
        
        break;
        case 2:
        case 3:
        case 4:
        case 5:
        System.out.println("SPRING");
        break;
        case 6:
        case 7:
        case 8:
        case 9:
        System.out.println("RAINING");
        break;
    default:
    System.out.println("invalid Number");
        break;
}
    }
}
