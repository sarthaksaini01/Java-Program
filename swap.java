public class swap {
    public static void main(String[] args) {
        int a = 12;
        int b = 34;
        int c = 11;

        int temp = a;
        a = b;  // a gets b's value
        b = c;  // b gets c's value
        c = temp; // c gets original a's value

        System.out.println("After swapping: a = " + a + ", b = " + b + ", c = " + c);
    }
}
