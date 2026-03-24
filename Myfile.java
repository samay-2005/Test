import java.util.Scanner;

public class Myfile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input two numbers
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        // Addition
        int sum = num1 + num2;

        // Output result
        System.out.println("Sum = " + sum);

        sc.close();
    }
}
