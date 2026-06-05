import java.util.* ;
public class EvenOddChecker {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in) ;
        int number = sc.nextInt() ;
        System.out.print((number%2==0) ?"Even":"Odd") ;
        sc.close();
    }
}
