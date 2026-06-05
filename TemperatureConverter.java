import java.util.* ;
public class TemperatureConverter {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in) ;
        double fahrenheit = sc.nextDouble() ;
        double celsius = ( fahrenheit - 32) * 5/9 ;
        System.out.print(fahrenheit+"="+celsius) ;
        sc.close();
    }
}
