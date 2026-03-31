import java.util.Scanner;
public class problem3 {
    public static void main(String[] args){
        Scanner SS= new Scanner(System.in);
        System.out.println("Enter temperature in faren");
        double temp=SS.nextDouble();
        double celcius= (temp-32)*5/9;
        System.out.println( "The "+temp+" farenhoet is "+celcius+" celcius");
    }
    
}
