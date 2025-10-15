import java.util.Scanner;
public class Rev {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), rev = 0;
        while(n>0){
            int x = n %10;
            rev = (rev * 10)+x;
            n=n/10;
        }
        System.err.println(rev);
    }
    
}
