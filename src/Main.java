import java.util.Scanner;

public class Main {

    public static int recursiveFactorial(int n)
    {
        if ( n == 1)
            return 1;
        else {
            return n * recursiveFactorial(n - 1);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();

        System.out.println("The factorial of " + number + " is: " + recursiveFactorial(number));
    }
}