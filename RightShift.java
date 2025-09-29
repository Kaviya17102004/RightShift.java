import java.util.Scanner;
public class RightShift {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.print("Enter how many times to shift right: ");
        int shift = sc.nextInt();

        int result = num >> shift;

        System.out.println(num + " >> " + shift + " = " + result);

        sc.close();
    }
}
