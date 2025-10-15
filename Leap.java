import java.util.Scanner;
class Leap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int y = sc.nextInt();
        boolean leap = (y % 4 == 0 && y % 100 != 0) || (y % 400 == 0);
        System.out.println(leap ? "Leap Year" : "Not Leap Year");
    }
}
