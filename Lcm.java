import java.util.Scanner;

class GfG {
    public static int findLCM(int a, int b) {
        int lar = Math.max(a, b);
        int small = Math.min(a, b);
        for (int i = lar; ; i += lar) {
            if (i % small == 0)
                return i;
        }
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the first integer (a): ");
        int a = scanner.nextInt();
        System.out.print("Enter the second integer (b): ");
        int b = scanner.nextInt();
        scanner.close();
        int lcm = findLCM(a, b);
        System.out.println("\nThe LCM of " + a + " and " + b + " is " + lcm);
    }
}