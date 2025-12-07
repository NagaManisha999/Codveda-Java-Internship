import java.util.Scanner;

public class FactorialRecursion {

    public static int factorial(int n) {
        if (n < 0) {
            return -1;
        }
        if (n == 0) {
            return 1;
        }
        return n * factorial(n - 1);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        int result = factorial(num);

        if (result == -1) {
            System.out.println("Factorial of negative numbers is not defined.");
        } else {
            System.out.println("Factorial of " + num + " = " + result);
        }

        sc.close();   
    }
}
