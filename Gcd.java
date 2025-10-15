import java.util.Scanner;

public class Gcd {
    public static int findGcd(int a, int b) {
        while (a > 0 && b > 0) {
            if (a > b) {
                a = a % b;
            } else {
                b = b % a;
            }
        }
        
        if (a == 0) {
            return b;
        }
        return a;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first integer (n1): ");
        int n1 = scanner.nextInt();

        System.out.print("Enter the second integer (n2): ");
        int n2 = scanner.nextInt();
        
        scanner.close();

        int gcd = findGcd(n1, n2);

        System.out.println("\nGCD of " + n1 + " and " + n2 + " is: " + gcd);
    }
}