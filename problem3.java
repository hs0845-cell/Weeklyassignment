import java.util.Scanner;
public class problem3 {
    public static void main(String[] args){
        Scanner SS= new Scanner(System.in);
        System.out.println("Enter temperature in celcius");
        double temp=SS.nextDouble();
        double faren= (temp*9/5)+32;
        System.out.println( "The "+temp+" celsius is "+faren+" fahrenheit");
    }
    
}
