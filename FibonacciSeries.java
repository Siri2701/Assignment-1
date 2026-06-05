import java.util.Scanner;

public class FibonacciSeries {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in) ;
        int n = sc.nextInt(), t1 = 0, t2 = 1;
        System.out.print("Fibonacci Series: ");
        for (int i = 1; i <= n; i++) {
            System.out.print(t1 + " ");
            int sum = t1 + t2;
            t1 = t2;
            t2 = sum;
        }

    }
}
