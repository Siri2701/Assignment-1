import java.util.Scanner;

public class ArrayOperations {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] numbers = new int[n];
        for(int i=0;i<n;i++){
            numbers[i]=sc.nextInt();
        }
        int sum = 0;
        for(int j : numbers) {
            sum += n;
        }
        System.out.println("Array sum: " + sum);
    }
}
